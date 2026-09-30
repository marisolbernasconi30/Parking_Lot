import { CLIENTES_URL, RESERVA_URL, PAGOS_URL , apiFetch} from './config.js';

const parametros = new URLSearchParams(window.location.search);
const idUser = parametros.get("id");
let ReserveSeleccionadaFicha = null;
// ---------------------------------------------
// TOAST (mismo que en crearCliente)
// ---------------------------------------------
function mostrarToast(mensaje, tipo) {
    const toast = document.getElementById("toast");
    toast.textContent = mensaje;
    toast.className = "toast mostrar " + tipo;

    setTimeout(() => {
        toast.className = "toast " + tipo;
    }, 3000);
}

// ---------------------------------------------
// CARGAR DATOS DEL CLIENTE
// ---------------------------------------------
async function cargarCliente() {

    try {
        const respuesta = await apiFetch(`${CLIENTES_URL}/${idUser}`);

        if (!respuesta.ok) {
            throw new Error("Error al obtener el cliente");
        }

        const cliente = await respuesta.json();

        document.getElementById("name").value = cliente.name;
        document.getElementById("lastname").value = cliente.lastname;
        document.getElementById("phone").value = cliente.phone;
        document.getElementById("vehiclePlate").value = cliente.vehiclePlate;
        document.getElementById("fechaAltaCliente").value = cliente.fechaAltaCliente;
        document.getElementById("fechaBajaCliente").value = cliente.fechaBajaCliente;
    } catch (error) {
        console.error(error);
        mostrarToast("Error al cargar los datos del cliente", "error");
    }
}

// ---------------------------------------------
// GUARDAR CAMBIOS (PUT)
// ---------------------------------------------
function editarCliente() {

    const cliente = {
        name: document.getElementById("name").value,
        lastname: document.getElementById("lastname").value,
        phone: document.getElementById("phone").value,
        vehiclePlate: document.getElementById("vehiclePlate").value,
        fechaAltaCliente: document.getElementById("fechaAltaCliente").value,
        fechaBajaCliente: document.getElementById("fechaBajaCliente").value,
    };

    apiFetch(`${CLIENTES_URL}/${idUser}`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(cliente)
    })
        .then(response => {
            if (!response.ok) {
                throw new Error("HTTP error: " + response.status);
            }
            return response.json();
        })
        .then(data => {
            console.log("Cliente actualizado:", data);
            mostrarToast("Cliente actualizado con éxito", "exito");
        })
        .catch(error => {
            console.error("Error:", error);
            mostrarToast("Error al actualizar cliente", "error");
        });
}

// ---------------------------------------------
// Reserves DEL CLIENTE
// ---------------------------------------------
async function cargarReservesFicha() {

    try {
        const respuesta = await apiFetch(`${RESERVA_URL}/cliente/${idUser}`);
        if (!respuesta.ok) throw new Error("Error al obtener Reserves");

        const Reserves = await respuesta.json();
        const cuerpo = document.getElementById("fichaReserves");
        cuerpo.innerHTML = "";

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

        Reserves.forEach(Reserve => {

            const fila = document.createElement("tr");

            const badge = `
                <span class="badge-estado ${clasesBadge[Reserve.estadoPago]}">
                    ${etiquetasPago[Reserve.estadoPago]}
                </span>
            `;
            const botonPago = Reserve.estadoPago === "AL_DIA"
                ? `<span>—</span>`
                : `<button type="button" class="btn-pagar-ficha" data-id="${Reserve.id}">Pagar</button>`;

            fila.innerHTML = `
                <td>${Reserve.tipoEntrenamiento}</td>
                <td>${Reserve.fechaVencimiento}</td>
                <td>${etiquetasPago[Reserve.estadoPago]}</td>
                <td><button type="button" class="btn-ver-pagos" data-id="${Reserve.id}">Ver pagos</button></td>
                <td>${botonPago}</td>
            `;
            cuerpo.appendChild(fila);
        });

    } catch (error) {
        console.error(error);
        mostrarToast("No se pudieron obtener las Reserves", "error");
    }
}

document.getElementById("fichaReserves").addEventListener("click", async (event) => {

    // VER HISTORIAL DE PAGOS
    if (event.target.classList.contains("btn-ver-pagos")) {

        const ReserveId = event.target.dataset.id;

        try {
            const respuesta = await apiFetch(`${PAGOS_URL}/Reserve/${ReserveId}`);
            if (!respuesta.ok) throw new Error("Error al obtener pagos");

            const pagos = await respuesta.json();

            if (pagos.length === 0) {
                alert("Esta Reserva todavía no tiene pagos registrados.");
                return;
            }

            const detalle = pagos
                .map(p => `${p.fechaPago} — $${p.monto} (${p.metodoPago})`)
                .join("\n");

            alert("Historial de pagos:\n\n" + detalle);

        } catch (error) {
            console.error(error);
            mostrarToast("No se pudo obtener el historial de pagos", "error");
        }
    }

    // SELECCIONAR Reserva PARA PAGAR
    if (event.target.classList.contains("btn-pagar-ficha")) {

        ReserveSeleccionadaFicha = Number(event.target.dataset.id);
        document.getElementById("fichaFormPago").style.display = "block";

        const hoy = new Date().toISOString().split("T")[0];
        document.getElementById("fichaFechaPago").value = hoy;
    }
});

// ---------------------------------------------
// CONFIRMAR PAGO
// ---------------------------------------------
document.getElementById("btnConfirmarPagoFicha").addEventListener("click", async () => {

    const fechaPago = document.getElementById("fichaFechaPago").value;
    const monto = document.getElementById("fichaMonto").value;
    const metodoSeleccionado = document.querySelector('input[name="fichaMetodoPago"]:checked');

    if (!fechaPago || !monto || Number(monto) <= 0 || !metodoSeleccionado) {
        mostrarToast("Complete todos los campos del pago", "error");
        return;
    }

    const pago = {
        ReserveId: ReserveSeleccionadaFicha,
        fechaPago: fechaPago,
        monto: Number(monto),
        metodoPago: metodoSeleccionado.value
    };

    try {
        const respuesta = await apiFetch(PAGOS_URL, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(pago)
        });

        const data = await respuesta.json();

        if (!respuesta.ok) {
            throw new Error(data.mensaje || "Error al registrar el pago");
        }

        mostrarToast("Pago registrado correctamente", "exito");
        document.getElementById("fichaFormPago").style.display = "none";
        cargarReservesFicha();

    } catch (error) {
        console.error(error);
        mostrarToast(error.message, "error");
    }
});

// ---------------------------------------------
// EVENTOS Y CARGA INICIAL
// ---------------------------------------------

document.getElementById("btnGuardar").addEventListener("click", editarCliente);

cargarCliente();
cargarReservesFicha();