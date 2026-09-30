import { RESERVA_URL , apiFetch } from './config.js';

let paginaActual = 0;
const cantidadPorPagina = 10;
let totalPaginas = 0;

let estadoActual = "activas";
let modoListado = "paginado"; //VER ESTA LINEA

async function cargarReserves() {

    let url;

    if (estadoActual === "inactivas") {
        url = `${RESERVA_URL}/inactivas?page=${paginaActual}&size=${cantidadPorPagina}`;
    } else {
        url = `${RESERVA_URL}?page=${paginaActual}&size=${cantidadPorPagina}`;
    }

    try {

        const respuesta = await apiFetch(url);

        if (!respuesta.ok) {
            throw new Error("Error al obtener las Reservas");
        }

        const datos = await respuesta.json();
        totalPaginas = datos.totalPages;
        mostrarReserves(datos.content);
        actualizarBotones();

    } catch (error) {

        console.error(error);

    }
}

// BOTÓN ACTIVAS
document.getElementById("btnActivas").addEventListener("click", () => {

    estadoActual = "activas";
    paginaActual = 0;
    cargarReserves();

});

// BOTÓN INACTIVAS

document.getElementById("btnInactivas").addEventListener("click", () => {
    estadoActual = "inactivas";
    paginaActual = 0;
    cargarReserves();
});

// SIGUIENTE

document.getElementById("siguiente").addEventListener("click", () => {

    if (paginaActual < totalPaginas - 1) {
        paginaActual++;
        cargarReserves();
    }
});

// ANTERIOR

document.getElementById("anterior").addEventListener("click", () => {

    if (paginaActual > 0) {
        paginaActual--;
        cargarReserves();
    }
});

// MOSTRAR RESERVAS

function mostrarReserves(Reserves) {

    const cuerpo = document.getElementById("cuerpoTablaReserves");
    cuerpo.innerHTML = "";
    if (Reserves.length === 0) {
        cuerpo.innerHTML = `
            <tr>
                <td colspan="8">
                    No hay Reservas para mostrar.
                </td>
            </tr>
        `;
        return;
    }

    Reserves.forEach(Reserve => {

            const fila = document.createElement("tr");
    const estado = Reserve.activa
        ? "Activa"
        : "Inactiva";

    const etiquetasPago = {
        AL_DIA: "Pagada",
        POR_VENCER: "Por vencer",
        VENCIDA: "Vencida"
    };

    const clasesBadge = {
        AL_DIA: "badge-al-dia",
        POR_VENCER: "badge-por-vencer",
        VENCIDA: "badge-vencida"
    };

    const pago = `
        <span class="badge-estado ${clasesBadge[Reserve.estadoPago]}">
            ${etiquetasPago[Reserve.estadoPago]}
        </span>
    `;
        fila.innerHTML = `
            <td>${Reserve.name}</td>
            <td>${Reserve.lastname}</td>
            <td>${Reserve.phone}</td>
            <td>${Reserve.vehiclePlate}</td>
            <td>${Reserve.fechaAltaCliente}</td>
            <td>${Reserve.fechaBajaCliente}</td>
            <td>${estado}</td>
            <td>${pago}</td>
        `;
        cuerpo.appendChild(fila);
    });
}

// ACTUALIZAR PAGINACIÓN

function actualizarBotones() {

    const botonAnterior = document.getElementById("anterior");
    const botonSiguiente = document.getElementById("siguiente");
    botonAnterior.style.display = "inline-block";
    botonSiguiente.style.display = "inline-block";
    botonAnterior.disabled = paginaActual === 0;
    botonSiguiente.disabled = paginaActual >= totalPaginas - 1;
    const textoPagina = document.getElementById("paginaActual");
    textoPagina.style.display = "inline";
    textoPagina.textContent = `Página ${paginaActual + 1} de ${totalPaginas}`;
}

const btnVencidas = document.getElementById("btnVencidas");
const btnPorVencer = document.getElementById("btnPorVencer");
const btnAlDia = document.getElementById("btnAlDia");

async function cargarVencidas() {
    try {
        const respuesta = await apiFetch(
            `${RESERVA_URL}/vencidas`
        );
        if (!respuesta.ok) {
            throw new Error("Error al obtener Reserves vencidas");
        }
        const Reserves = await respuesta.json();
        mostrarReserves(Reserves);
        ocultarPaginacion();
    } catch (error) {
        console.error(error);
    }
}
async function cargarPorVencer() {

    try {
        const respuesta = await apiFetch(
            `${RESERVA_URL}/por-vencer`
        );
        if (!respuesta.ok) {
            throw new Error("Error al obtener Reservas por vencer");
        }
        const Reserves = await respuesta.json();
        mostrarReserves(Reserves);
        ocultarPaginacion();
    } catch (error) {
        console.error(error);
    }
}
async function cargarAlDia() {

    try {
        const respuesta = await apiFetch(
            `${RESERVA_URL}/al-dia`
        );
        if (!respuesta.ok) {
            throw new Error("Error al obtener Reservas al día");
        }
        const Reserves = await respuesta.json();
        mostrarReserves(Reserves);
        ocultarPaginacion();
    } catch (error) {
        console.error(error);
    }
}
btnVencidas.addEventListener("click", () => { cargarVencidas(); });
btnPorVencer.addEventListener("click", () => { cargarPorVencer(); });
btnAlDia.addEventListener("click", () => { cargarAlDia(); });

function ocultarPaginacion() {

    document.getElementById("anterior").style.display = "none";
    document.getElementById("siguiente").style.display = "none";
    document.getElementById("paginaActual").style.display = "none";
}

// CARGAR PRIMERA PÁGINA
cargarReserves();