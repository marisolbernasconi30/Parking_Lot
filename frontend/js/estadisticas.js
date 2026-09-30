import { ESTADISTICAS_URL, apiFetch, protegerPagina } from './config.js';

protegerPagina();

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

// ---------- OCUPACIÓN DE HOY ----------
async function cargarOcupacion() {
    try {
        const response = await apiFetch(`${ESTADISTICAS_URL}/ocupacion-hoy`);
        if (!response.ok) throw new Error("Error al obtener la ocupación");

        const datos = await response.json();

        document.getElementById("porcentajeOcupacion").textContent = `${datos.porcentaje}%`;
        document.getElementById("detalleOcupacion").textContent =
            `${datos.ocupados} de ${datos.totalParkings} ocupados ahora`;
    } catch (error) {
        console.error(error);
        document.getElementById("porcentajeOcupacion").textContent = "—";
    }
}

// ---------- INGRESO PROYECTADO ----------
async function cargarIngresoProyectado() {
    try {
        const response = await apiFetch(`${ESTADISTICAS_URL}/ingreso-proyectado`);
        if (!response.ok) throw new Error("Error al obtener el ingreso proyectado");

        const datos = await response.json();

        document.getElementById("ingresoProyectado").textContent =
            formatoMoneda.format(datos.proyectado);
        document.getElementById("detalleIngreso").textContent =
            `Cobrado: ${formatoMoneda.format(datos.cobrado)} · Por cobrar: ${formatoMoneda.format(datos.porCobrar)}`;
    } catch (error) {
        console.error(error);
        document.getElementById("ingresoProyectado").textContent = "—";
    }
}

// ---------- PAGOS PENDIENTES ----------
async function cargarPagosPendientes() {
    const tabla = document.getElementById("tablaPendientes");

    try {
        const response = await apiFetch(`${ESTADISTICAS_URL}/pagos-pendientes`);
        if (!response.ok) throw new Error("Error al obtener los pagos pendientes");

        const pendientes = await response.json();

        document.getElementById("cantidadPendientes").textContent = pendientes.length;

        if (pendientes.length === 0) {
            tabla.innerHTML = `<tr><td colspan="5">No hay pagos pendientes.</td></tr>`;
            return;
        }

        tabla.innerHTML = "";
        pendientes.forEach(p => {
            const fila = document.createElement("tr");
            fila.innerHTML = `
                <td>${p.cliente}</td>
                <td>#${p.idParking}</td>
                <td>${formatearFecha(p.checkIn)}</td>
                <td>${formatearFecha(p.checkOut)}</td>
                <td>${formatoMoneda.format(p.monto)}</td>
            `;
            tabla.appendChild(fila);
        });
    } catch (error) {
        console.error(error);
        tabla.innerHTML = `<tr><td colspan="5">No se pudieron cargar los pagos pendientes.</td></tr>`;
    }
}

// ---------- PARKINGS OCUPADOS ----------
async function cargarOcupados() {
    const tabla = document.getElementById("tablaOcupados");

    try {
        const response = await apiFetch(`${ESTADISTICAS_URL}/ocupados`);
        if (!response.ok) throw new Error("Error al obtener los ocupados");

        const ocupados = await response.json();

        if (ocupados.length === 0) {
            tabla.innerHTML = `<tr><td colspan="6">No hay parkings ocupados en este momento.</td></tr>`;
            return;
        }

        tabla.innerHTML = "";
        ocupados.forEach(o => {
            const fila = document.createElement("tr");
            const estadoPago = o.pagado
                ? `<span style="color: green;">Pagado</span>`
                : `<span style="color: #c0392b;">Pendiente</span>`;

            fila.innerHTML = `
                <td>#${o.idParking}</td>
                <td>${o.cliente}</td>
                <td>${formatearFecha(o.checkIn)}</td>
                <td>${formatearFecha(o.checkOut)}</td>
                <td>${estadoPago}</td>
                <td>${formatoMoneda.format(o.monto)}</td>
            `;
            tabla.appendChild(fila);
        });
    } catch (error) {
        console.error(error);
        tabla.innerHTML = `<tr><td colspan="6">No se pudieron cargar los parkings ocupados.</td></tr>`;
    }
}

// ---------- CARGAR TODO ----------
cargarOcupacion();
cargarIngresoProyectado();
cargarPagosPendientes();
cargarOcupados();