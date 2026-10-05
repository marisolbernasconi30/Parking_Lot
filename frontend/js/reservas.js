import { RESERVA_URL, apiFetch, protegerPagina } from './config.js';
 
protegerPagina();
 
const formatoMoneda = new Intl.NumberFormat("es-AR", {
    style: "currency",
    currency: "ARS"
});
 
let todasLasReservas = [];
let filtroActual = "ACTIVA"; // "ACTIVA" | "VENCIDA" | "POR_VENCER"
 
let paginaActual = 0;
const cantidadPorPagina = 10;
let totalPaginas = 1;
 
const UNA_HORA_EN_MS = 60 * 60 * 1000;
 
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
 
const clasesEstado = {
    PENDIENTE: "badge-por-vencer",
    ACTIVA: "badge-al-dia",
    VENCIDA: "badge-vencida"
};
 
// ---------- TRAER TODAS LAS RESERVAS VIGENTES (no canceladas) ----------
async function cargarReservas() {
    const cuerpo = document.getElementById("cuerpoTablaReserva");
    cuerpo.innerHTML = `<tr><td colspan="7">Cargando...</td></tr>`;
 
    try {
        const respuesta = await apiFetch(`${RESERVA_URL}/resumen`);
        if (!respuesta.ok) throw new Error("Error al obtener las reservas");
 
        todasLasReservas = await respuesta.json();
        paginaActual = 0;
        mostrarPagina();
    } catch (error) {
        console.error(error);
        cuerpo.innerHTML = `<tr><td colspan="7">No se pudieron cargar las reservas.</td></tr>`;
    }
}
 
// ---------- FILTRAR ----------
function obtenerFiltradas() {
    const ahora = new Date();
 
    if (filtroActual === "ACTIVA") {
        return todasLasReservas.filter(r => r.estado === "ACTIVA");
    }
 
    if (filtroActual === "VENCIDA") {
        return todasLasReservas.filter(r => r.estado === "VENCIDA");
    }
 
    if (filtroActual === "POR_VENCER") {
        return todasLasReservas.filter(r => {
            if (r.estado !== "ACTIVA") return false;
            const checkOut = new Date(r.checkOut);
            return (checkOut - ahora) <= UNA_HORA_EN_MS;
        });
    }
 
    return todasLasReservas;
}
 
function mostrarPagina() {
    const filtradas = obtenerFiltradas();
 
    totalPaginas = Math.max(1, Math.ceil(filtradas.length / cantidadPorPagina));
    if (paginaActual >= totalPaginas) paginaActual = totalPaginas - 1;
 
    const inicio = paginaActual * cantidadPorPagina;
    const pagina = filtradas.slice(inicio, inicio + cantidadPorPagina);
 
    renderizarTabla(pagina);
    actualizarBotonesPaginacion();
}
 
function renderizarTabla(reservas) {
    const cuerpo = document.getElementById("cuerpoTablaReserva");
 
    if (reservas.length === 0) {
        cuerpo.innerHTML = `<tr><td colspan="7">No hay reservas para mostrar.</td></tr>`;
        return;
    }
 
    cuerpo.innerHTML = "";
    reservas.forEach(r => {
        const fila = document.createElement("tr");
 
        const estado = `
            <span class="badge-estado ${clasesEstado[r.estado] ?? ""}">
                ${etiquetasEstado[r.estado] ?? r.estado}
            </span>
        `;
        const pago = r.pagada
            ? `<span style="color: green;">Pagado</span>`
            : `<span style="color: #c0392b;">Pendiente</span>`;
 
        fila.innerHTML = `
            <td>#${r.idParking}</td>
            <td>${r.cliente}</td>
            <td>${formatearFecha(r.checkIn)}</td>
            <td>${formatearFecha(r.checkOut)}</td>
            <td>${estado}</td>
            <td>${pago}</td>
            <td>${formatoMoneda.format(r.monto)}</td>
        `;
        cuerpo.appendChild(fila);
    });
}
 
function actualizarBotonesPaginacion() {
    const botonAnterior = document.getElementById("anterior");
    const botonSiguiente = document.getElementById("siguiente");
    const textoPagina = document.getElementById("paginaActual");
 
    botonAnterior.disabled = paginaActual === 0;
    botonSiguiente.disabled = paginaActual >= totalPaginas - 1;
    textoPagina.textContent = `Página ${paginaActual + 1} de ${totalPaginas}`;
}
 
document.getElementById("anterior").addEventListener("click", () => {
    if (paginaActual > 0) {
        paginaActual--;
        mostrarPagina();
    }
});
 
document.getElementById("siguiente").addEventListener("click", () => {
    if (paginaActual < totalPaginas - 1) {
        paginaActual++;
        mostrarPagina();
    }
});
 
document.getElementById("btnActivas").addEventListener("click", () => {
    filtroActual = "ACTIVA";
    paginaActual = 0;
    mostrarPagina();
});
 
document.getElementById("btnInactivas").addEventListener("click", () => {
    filtroActual = "VENCIDA";
    paginaActual = 0;
    mostrarPagina();
});
 
document.getElementById("btnPorVencer").addEventListener("click", () => {
    filtroActual = "POR_VENCER";
    paginaActual = 0;
    mostrarPagina();
});
 
cargarReservas();
 