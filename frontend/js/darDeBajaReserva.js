import { CLIENTES_URL, RESERVA_URL , apiFetch} from "./config.js";

const formBuscar = document.getElementById("formBuscar");
const vehiclePlateInput = document.getElementById("vehiclePlate");

const datosUsuario = document.getElementById("datosUsuario");
const contenedorReserves = document.getElementById("contenedorReserves");

const nombreUsuario = document.getElementById("nombreUsuario");
const apellidoUsuario = document.getElementById("apellidoUsuario");
const vehiclePlateUsuario = document.getElementById("vehiclePlateUsuario");

const tablaReserves = document.getElementById("tablaReserves");

let clienteActual = null;


// BUSCAR USUARIO
formBuscar.addEventListener("submit", async function (event) {

    event.preventDefault();

    const vehiclePlate = vehiclePlateInput.value.trim();

    if (vehiclePlate === "") {
        alert("Ingrese un vehiclePlate.");
        return;
    }

    try {

        // Buscar cliente por vehiclePlate
        const respuestaCliente = await apiFetch(
            `${CLIENTES_URL}/vehiclePlate/${vehiclePlate}`
        );

        if (!respuestaCliente.ok) {
            throw new Error("Cliente no encontrado");
        }

        const cliente = await respuestaCliente.json();

        clienteActual = cliente;

        // Mostrar datos
        nombreUsuario.textContent = cliente.nombre;
        apellidoUsuario.textContent = cliente.apellido;
        vehiclePlateUsuario.textContent = cliente.vehiclePlate;

        datosUsuario.style.display = "block";

        // Buscar Reserves
        await cargarReserves(cliente.id);

    } catch (error) {

        console.error(error);

        datosUsuario.style.display = "none";
        contenedorReserves.style.display = "none";

        alert("No se encontró ningún usuario con ese vehiclePlate.");
    }
});


// CARGAR Reserves DEL USUARIO
async function cargarReserves(clienteId) {

    try {

        const respuesta = await apiFetch(
            `${RESERVA_URL}/cliente/${clienteId}`
        );

        if (!respuesta.ok) {
            throw new Error("Error al obtener las Reserves");
        }

        const Reserves = await respuesta.json();

        mostrarReserves(Reserves);

    } catch (error) {

        console.error(error);
        alert("No se pudieron obtener las Reserves.");
    }
}


// MOSTRAR Reserves
function mostrarReserves(Reserves) {

    tablaReserves.innerHTML = "";

    if (Reserves.length === 0) {

        tablaReserves.innerHTML = `
            <tr>
                <td colspan="5">
                    El usuario no tiene Reserves.
                </td>
            </tr>
        `;

        contenedorReserves.style.display = "block";

        return;
    }

    Reserves.forEach(Reserve => {

        const fila = document.createElement("tr");

        const estado = Reserve.activa
            ? "Activa"
            : "Inactiva";

        fila.innerHTML = `
            <td>${Reserve.tipoEntrenamiento}</td>
            <td>${Reserve.fechaInicio}</td>
            <td>${Reserve.fechaVencimiento ?? "-"}</td>
            <td>${estado}</td>
            <td>
                ${
                    Reserve.activa
                        ? `
                            <button
                                class="btn-dar-de-baja"
                                data-id="${Reserve.id}">
                                Dar de baja
                            </button>
                          `
                        : "-"
                }
            </td>
        `;

        tablaReserves.appendChild(fila);
    });
    contenedorReserves.style.display = "block";
}


// DAR DE BAJA UNA Reserva
async function darDeBajaReserve(id) {

    const confirmar = confirm(
        "¿Está seguro de que desea dar de baja esta Reserva?"
    );

    if (!confirmar) {
        return;
    }

    try {

        const respuesta = await apiFetch(
            `${RESERVA_URL}/${id}/cancelar`,
            {
                method: "PUT"
            }
        );

        if (!respuesta.ok) {
            throw new Error(
                "No se pudo dar de baja la Reserva"
            );
        }

        alert("Reserva dada de baja correctamente.");
        // Volver a cargar las Reserves
        await cargarReserves(clienteActual.id);

    } catch (error) {

        console.error(error);
        alert("No se pudo dar de baja la Reserva.");
    }
}


// BOTONES GENERADOS DINÁMICAMENTE
document.addEventListener("click", function (event) {

    if (
        event.target.classList.contains("btn-dar-de-baja")
    ) {

        const id = event.target.dataset.id;
        darDeBajaReserve(id);
    }

});