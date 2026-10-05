import { CLIENTES_URL, RESERVA_URL, apiFetch } from "./config.js";
 
const formBuscar = document.getElementById("formBuscar");
const vehiclePlateInput = document.getElementById("vehiclePlate");
 
const datosUsuario = document.getElementById("datosUsuario");
const contenedorReserva = document.getElementById("contenedorReserva");
 
const nombreUsuario = document.getElementById("nombreUsuario");
const apellidoUsuario = document.getElementById("apellidoUsuario");
const phoneUsuario = document.getElementById("phoneUsuario");
 
const tablaReserva = document.getElementById("tablaReserva");
 
let clienteActual = null;
 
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
 
const etiquetasEstado = {
    PENDIENTE: "Pendiente",
    ACTIVA: "Activa",
    VENCIDA: "Vencida"
};
 
// BUSCAR USUARIO
formBuscar.addEventListener("submit", async function (event) {
    event.preventDefault();
 
    const vehiclePlate = vehiclePlateInput.value.trim();
 
    if (vehiclePlate === "") {
        alert("Ingrese una patente.");
        return;
    }
 
    try {
        const respuestaCliente = await apiFetch(
            `${CLIENTES_URL}/vehiclePlate/${encodeURIComponent(vehiclePlate)}`
        );
 
        if (!respuestaCliente.ok) {
            throw new Error("Cliente no encontrado");
        }
 
        const cliente = await respuestaCliente.json();
        clienteActual = cliente;
 
        nombreUsuario.textContent = cliente.name;
        apellidoUsuario.textContent = cliente.lastname;
        phoneUsuario.textContent = cliente.phone;
 
        datosUsuario.style.display = "block";
 
        await cargarReservas(cliente.idUser);
    } catch (error) {
        console.error(error);
        datosUsuario.style.display = "none";
        contenedorReserva.style.display = "none";
        alert("No se encontró ningún usuario con esa patente.");
    }
});
 
// CARGAR RESERVAS DEL CLIENTE
async function cargarReservas(idUser) {
    try {
        const respuesta = await apiFetch(`${RESERVA_URL}/cliente/${idUser}`);
 
        if (!respuesta.ok) {
            throw new Error("Error al obtener las reservas");
        }
 
        const reservas = await respuesta.json();
        mostrarReservas(reservas);
    } catch (error) {
        console.error(error);
        alert("No se pudieron obtener las reservas.");
    }
}
 
// MOSTRAR RESERVAS
function mostrarReservas(reservas) {
    tablaReserva.innerHTML = "";
 
    if (reservas.length === 0) {
        tablaReserva.innerHTML = `<tr><td colspan="5">El usuario no tiene reservas.</td></tr>`;
        contenedorReserva.style.display = "block";
        return;
    }
 
    reservas.forEach(r => {
        const fila = document.createElement("tr");
 
        // Solo tiene sentido cancelar una reserva que todavía no venció
        const puedeCancelarse = r.estado !== "VENCIDA";
 
        fila.innerHTML = `
            <td>#${r.idParking}</td>
            <td>${formatearFecha(r.checkIn)}</td>
            <td>${formatearFecha(r.checkOut)}</td>
            <td>${etiquetasEstado[r.estado] ?? r.estado}</td>
            <td>
                ${puedeCancelarse
                    ? `<button class="btn-dar-de-baja" data-id="${r.idReserve}">Cancelar</button>`
                    : "-"}
            </td>
        `;
 
        tablaReserva.appendChild(fila);
    });
 
    contenedorReserva.style.display = "block";
}
 
// CANCELAR UNA RESERVA (borrado lógico: ya existe DELETE /reserve/delete/{id})
async function darDeBajaReserve(id) {
    const confirmar = confirm("¿Está seguro de que desea cancelar esta reserva?");
    if (!confirmar) return;
 
    try {
        const respuesta = await apiFetch(`${RESERVA_URL}/delete/${id}`, {
            method: "DELETE"
        });
 
        if (!respuesta.ok) {
            throw new Error("No se pudo cancelar la reserva");
        }
 
        alert("Reserva cancelada correctamente.");
        await cargarReservas(clienteActual.idUser);
    } catch (error) {
        console.error(error);
        alert("No se pudo cancelar la reserva.");
    }
}
 
// BOTONES GENERADOS DINÁMICAMENTE
document.addEventListener("click", function (event) {
    if (event.target.classList.contains("btn-dar-de-baja")) {
        const id = event.target.dataset.id;
        darDeBajaReserve(id);
    }
});