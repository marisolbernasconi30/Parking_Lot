import { PAGOS_URL, CLIENTES_URL, RESERVA_URL ,apiFetch } from './config.js';

// VARIABLES

let clienteActual = null;
let ReserveSeleccionada = null;

// ELEMENTOS
const vehiclePlateInput = document.getElementById("vehiclePlate");
const btnBuscar = document.getElementById("btnBuscar");
const tablaReserves = document.getElementById("tablaReserva");
const contenedorReserves = document.getElementById("contenedorReserva");
const datosCliente = document.getElementById("datosCliente");
const datosPago = document.getElementById("datosPago");
const btnRegistrarPago = document.getElementById("btnRegistrarPago");

// BUSCAR CLIENTE POR vehiclePlate

async function buscarCliente() {

    const vehiclePlate = vehiclePlateInput.value.trim();

    if (vehiclePlate === "") {
        alert("Ingrese un vehiclePlate");
        return;
    }

    try {
        console.log("Buscando cliente con vehiclePlate:", vehiclePlate);
        const response = await apiFetch(
            `${CLIENTES_URL}/vehiclePlate/${vehiclePlate}`
        );
        if (!response.ok) {
            throw new Error("Cliente no encontrado");
        }
        const cliente = await response.json();
        console.log("Cliente encontrado:", cliente);
        // Guardamos el cliente
        clienteActual = cliente;
        // Mostramos sus datos
        document.getElementById("nombreCliente").textContent = cliente.nombre;
        document.getElementById("apellidoCliente").textContent = cliente.apellido;
        document.getElementById("vehiclePlate").textContent = cliente.vehiclePlate;
        datosCliente.style.display = "block";
        // Buscamos sus Reserves
        await cargarReserves(cliente.idUser); //aca hay un problema 
    } catch (error) {
        console.error(error);
        alert("No se encontró ningún usuario con ese vehiclePlate");
    }

}

// CARGAR Reserves

async function cargarReserves(clienteId) {
    try {
        const response = await apiFetch(`${RESERVA_URL}/cliente/${clienteId}`);
        if (!response.ok) throw new Error("Error al obtener las Reserves");
        const Reserves = await response.json();
        mostrarReserves(Reserves); // ya no hace falta "ReservesConPago"
    } catch (error) {
        console.error(error);
        alert("No se pudieron obtener las Reserves");
    }
}

const etiquetasPago = {
    AL_DIA: "Al día",
    POR_VENCER: "Por vencer",
    VENCIDA: "Vencida"
};

const clasesBadge = {
    AL_DIA: "badge-al-dia",
    POR_VENCER: "badge-por-vencer",
    VENCIDA: "badge-vencida"
};

// MOSTRAR Reserves

function mostrarReserves(Reserves) {
    tablaReserves.innerHTML = "";

    if (Reserves.length === 0) {
        tablaReserves.innerHTML = `<tr><td colspan="5">El usuario no tiene Reserves.</td></tr>`;
        contenedorReserves.style.display = "block";
        return;
    }

    const etiquetas = {
        AL_DIA: "ACTIVA",
        POR_VENCER: "POR VENCER",
        VENCIDA: "VENCIDA"
    };

    const clasesBadge = {
        AL_DIA: "badge-al-dia",
        POR_VENCER: "badge-por-vencer",
        VENCIDA: "badge-vencida"
    };

    Reserves.forEach(Reserve => {
        const fila = document.createElement("tr");

        const estado = `
            <span class="badge-estado ${clasesBadge[Reserve.estadoPago]}">
                ${etiquetas[Reserve.estadoPago]}
            </span>
        `;

        const boton = Reserve.estadoPago === "AL_DIA"
            ? `<span>YA PAGADA</span>`
            : `<button type="button" class="btn-seleccionar" data-id="${Reserve.id}">Seleccionar</button>`;


        fila.innerHTML = `
            <td>${Reserve.tipoEntrenamiento}</td>
            <td>${Reserve.fechaInicio}</td>
            <td>${Reserve.fechaBaja ?? "-"}</td>
            <td>${estado}</td>
            <td>${boton}</td>
        `;
        tablaReserves.appendChild(fila);
    });

    contenedorReserves.style.display = "block";
}

function fechaLocal(fechaString) {

    const [año, mes, dia] = fechaString.split("-");

    return new Date(
        Number(año),
        Number(mes) - 1,
        Number(dia)
    );
}

// SELECCIONAR Reserva

tablaReserves.addEventListener(
    "click",
    function (event) {

        if (
            !event.target.classList.contains("btn-seleccionar")
        ) {
            return;
        }

        const ReserveId = event.target.dataset.id;

        console.log("Reserva seleccionada:", ReserveId);

        // Guardamos solamente el ID

        ReserveSeleccionada = Number(ReserveId);
        console.log("ID guardado:", ReserveSeleccionada);
        // Mostrar datos del pago
        datosPago.style.display = "block";
        // Ponemos la fecha actual
        ponerFechaActual();
        // Marcamos visualmente la fila

        document
            .querySelectorAll(".btn-seleccionar")
            .forEach(boton => {
                boton.style.fontWeight =
                    "normal";
            });

        event.target.style.fontWeight = "bold";
    }
);

// PONER FECHA ACTUAL

function ponerFechaActual() {

    const hoy = new Date();
    const año = hoy.getFullYear();
    const mes = String(hoy.getMonth() + 1).padStart(2, "0");
    const dia = String(hoy.getDate()).padStart(2, "0");
    const fecha = `${año}-${mes}-${dia}`;
    document.getElementById("fechaPago").value = fecha;
}

// REGISTRAR PAGO

async function registrarPago() {

    // COMPROBAR Reserva

    if (ReserveSeleccionada === null) {
        alert("Seleccione una Reserva");
        return;
    }

    // FECHA

    const fechaPago = document.getElementById("fechaPago").value;

    if (fechaPago === "") {
        alert("Ingrese la fecha del pago");
        return;
    }

    // MONTO

    const monto = document.getElementById("monto").value;

    if (monto === "" || Number(monto) <= 0) {
        alert("Ingrese un monto válido");
        return;
    }

    // MÉTODO DE PAGO

    const metodoSeleccionado = document.querySelector('input[name="metodoPago"]:checked');

    if (!metodoSeleccionado) {
        alert("Seleccione un método de pago");
        return;
    }

    const metodoPago = metodoSeleccionado.value;

    // OBJETO QUE MANDAREMOS AL BACKEND
    const pago = {
        ReserveId: ReserveSeleccionada,
        fechaPago: fechaPago,
        monto: Number(monto),
        metodoPago: metodoPago
    };

    console.log("Pago que voy a enviar:", pago);

    // POST

    try {
        const response = await apiFetch(PAGOS_URL, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(pago)
        });

        const data = await response.json();

        if (!response.ok) {
            throw new Error(data.mensaje || "Error al registrar el pago");
        }

        console.log("Pago registrado:", data);
        alert("Pago registrado correctamente");
        limpiarPago();
        // recargar Reserves para reflejar el nuevo estado
        if (clienteActual) {
            await cargarReserves(clienteActual.id);
        }
    } catch (error) {
        console.error("Error:", error);
        alert(error.message);
    }
}

// LIMPIAR DATOS DEL PAGO

function limpiarPago() {

    ReserveSeleccionada = null;

    document.getElementById("monto").value = "";

    document.querySelectorAll('input[name="metodoPago"]').forEach(radio => {
        radio.checked = false;
    });
    datosPago.style.display = "none";
}

// EVENTOS

btnBuscar.addEventListener("click", buscarCliente);

btnRegistrarPago.addEventListener("click", registrarPago);