import { PAGOS_URL, CLIENTES_URL, RESERVA_URL, apiFetch, protegerPagina } from './config.js';
 
protegerPagina();
 
let clienteActual = null;
let reservaSeleccionada = null;
let reservasDelCliente = []; // guardamos la última lista para poder buscar el monto al seleccionar
 
// ELEMENTOS
const vehiclePlateInput = document.getElementById("vehiclePlate");
const btnBuscar = document.getElementById("btnBuscar");
const tablaReservas = document.getElementById("tablaReserva");
const contenedorReservas = document.getElementById("contenedorReserva");
const datosCliente = document.getElementById("datosCliente");
const datosPago = document.getElementById("datosPago");
const btnRegistrarPago = document.getElementById("btnRegistrarPago");
 
const formatoMoneda = new Intl.NumberFormat("es-AR", {
    style: "currency",
    currency: "ARS"
});
 
function formatearFecha(fechaISO) {
    if (!fechaISO) return "-";
    const fecha = new Date(fechaISO);
    return fecha.toLocaleString("es-AR", {
        day: "2-digit",
        month: "2-digit",
        hour: "2-digit",
        minute: "2-digit"
    });
}
 
// BUSCAR CLIENTE POR PATENTE
async function buscarCliente() {
    const vehiclePlate = vehiclePlateInput.value.trim();
 
    if (vehiclePlate === "") {
        alert("Ingrese una patente");
        return;
    }
 
    try {
        const response = await apiFetch(
            `${CLIENTES_URL}/vehiclePlate/${encodeURIComponent(vehiclePlate)}`
        );
        if (!response.ok) throw new Error("Cliente no encontrado");
 
        const cliente = await response.json();
        clienteActual = cliente;
 
        document.getElementById("nombreCliente").textContent = cliente.name;
        document.getElementById("apellidoCliente").textContent = cliente.lastname;
        document.getElementById("phoneUsuario").textContent = cliente.phone;
 
        datosCliente.style.display = "block";
 
        await cargarReservas(cliente.idUser);
    } catch (error) {
        console.error(error);
        alert("No se encontró ningún cliente con esa patente");
    }
}
 
// CARGAR RESERVAS DEL CLIENTE
async function cargarReservas(idUser) {
    try {
        const response = await apiFetch(`${RESERVA_URL}/cliente/${idUser}`);
        if (!response.ok) throw new Error("Error al obtener las reservas");
 
        const reservas = await response.json();
        reservasDelCliente = reservas;
        mostrarReservas(reservas);
    } catch (error) {
        console.error(error);
        alert("No se pudieron obtener las reservas");
    }
}
 
// MOSTRAR RESERVAS
function mostrarReservas(reservas) {
    tablaReservas.innerHTML = "";
 
    if (reservas.length === 0) {
        tablaReservas.innerHTML = `<tr><td colspan="5">El cliente no tiene reservas.</td></tr>`;
        contenedorReservas.style.display = "block";
        return;
    }
 
    reservas.forEach(r => {
        const fila = document.createElement("tr");
 
        const boton = r.pagada
            ? `<span>YA PAGADA</span>`
            : `<button type="button" class="btn-seleccionar" data-id="${r.idReserve}">Seleccionar</button>`;
 
        fila.innerHTML = `
            <td>#${r.idParking}</td>
            <td>${formatearFecha(r.checkIn)}</td>
            <td>${formatearFecha(r.checkOut)}</td>
            <td>${formatoMoneda.format(r.monto)}</td>
            <td>${boton}</td>
        `;
        tablaReservas.appendChild(fila);
    });
 
    contenedorReservas.style.display = "block";
}
 
// SELECCIONAR RESERVA
tablaReservas.addEventListener("click", function (event) {
    if (!event.target.classList.contains("btn-seleccionar")) return;
 
    reservaSeleccionada = Number(event.target.dataset.id);
 
    // Buscamos el monto ya calculado por el backend para esta reserva
    const reserva = reservasDelCliente.find(r => r.idReserve === reservaSeleccionada);
    document.getElementById("monto").textContent = reserva
        ? formatoMoneda.format(reserva.monto)
        : "-";
 
    datosPago.style.display = "block";
    ponerFechaActual();
 
    document.querySelectorAll(".btn-seleccionar").forEach(boton => {
        boton.style.fontWeight = "normal";
    });
    event.target.style.fontWeight = "bold";
});
 
function ponerFechaActual() {
    const hoy = new Date();
    const anio = hoy.getFullYear();
    const mes = String(hoy.getMonth() + 1).padStart(2, "0");
    const dia = String(hoy.getDate()).padStart(2, "0");
    document.getElementById("fechaPago").value = `${anio}-${mes}-${dia}`;
}
 
// REGISTRAR PAGO
async function registrarPago() {
    if (reservaSeleccionada === null) {
        alert("Seleccione una reserva");
        return;
    }
 
    const fechaPago = document.getElementById("fechaPago").value;
    if (fechaPago === "") {
        alert("Ingrese la fecha del pago");
        return;
    }
 
    const metodoSeleccionado = document.querySelector('input[name="metodoPago"]:checked');
    if (!metodoSeleccionado) {
        alert("Seleccione un método de pago");
        return;
    }
 
    // El monto lo calcula el backend (PaymentService.calculateCostParking)
    // a partir de la reserva, así que solo mandamos el id.
    const pago = {
        idReserve: reservaSeleccionada
    };
 
    console.log("Pago que voy a enviar:", pago);
 
    try {
        const response = await apiFetch(`${PAGOS_URL}/createPayment`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(pago)
        });
 
        if (!response.ok) {
            throw new Error("Error al registrar el pago");
        }
 
        const data = await response.json();
        console.log("Pago registrado:", data);
        alert("Pago registrado correctamente");
        limpiarPago();
 
        if (clienteActual) {
            await cargarReservas(clienteActual.idUser);
        }
    } catch (error) {
        console.error("Error:", error);
        alert(error.message);
    }
}
 
function limpiarPago() {
    reservaSeleccionada = null;
    document.querySelectorAll('input[name="metodoPago"]').forEach(radio => {
        radio.checked = false;
    });
    datosPago.style.display = "none";
}
 
// EVENTOS
btnBuscar.addEventListener("click", buscarCliente);
btnRegistrarPago.addEventListener("click", registrarPago);