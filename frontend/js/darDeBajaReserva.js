import { CLIENTES_URL, ReserveES_URL } from "./config.js";

const formBuscar = document.getElementById("formBuscar");
const vehiclePlateInput = document.getElementById("vehiclePlate");

const datosUsuario = document.getElementById("datosUsuario");
const contenedorReservees = document.getElementById("contenedorReservees");

const nombreUsuario = document.getElementById("nombreUsuario");
const apellidoUsuario = document.getElementById("apellidoUsuario");
const vehiclePlateUsuario = document.getElementById("vehiclePlateUsuario");

const tablaReservees = document.getElementById("tablaReservees");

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
        const respuestaCliente = await fetch(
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

        // Buscar Reservees
        await cargarReservees(cliente.id);

    } catch (error) {

        console.error(error);

        datosUsuario.style.display = "none";
        contenedorReservees.style.display = "none";

        alert("No se encontró ningún usuario con ese vehiclePlate.");
    }
});


// CARGAR ReserveES DEL USUARIO
async function cargarReservees(clienteId) {

    try {

        const respuesta = await fetch(
            `${ReserveES_URL}/cliente/${clienteId}`
        );

        if (!respuesta.ok) {
            throw new Error("Error al obtener las Reservees");
        }

        const Reservees = await respuesta.json();

        mostrarReservees(Reservees);

    } catch (error) {

        console.error(error);
        alert("No se pudieron obtener las Reservees.");
    }
}


// MOSTRAR ReserveES
function mostrarReservees(Reservees) {

    tablaReservees.innerHTML = "";

    if (Reservees.length === 0) {

        tablaReservees.innerHTML = `
            <tr>
                <td colspan="5">
                    El usuario no tiene Reservees.
                </td>
            </tr>
        `;

        contenedorReservees.style.display = "block";

        return;
    }

    Reservees.forEach(Reserve => {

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

        tablaReservees.appendChild(fila);
    });
    contenedorReservees.style.display = "block";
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

        const respuesta = await fetch(
            `${ReserveES_URL}/${id}/cancelar`,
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
        // Volver a cargar las Reservees
        await cargarReservees(clienteActual.id);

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