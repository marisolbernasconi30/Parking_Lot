import { CLIENTES_URL , apiFetch} from "./config.js";

const form = document.querySelector("form");
const vehiclePlateInput = document.getElementById("vehiclePlate");

form.addEventListener("submit", async function (event) {

    event.preventDefault();

    const vehiclePlate = vehiclePlateInput.value.trim();

    if (vehiclePlate === "") {
        alert("Ingrese una patente.");
        return;
    }

    try {

        // 1. Buscar el cliente por vehiclePlate
        const respuestaCliente = await apiFetch(
            `${CLIENTES_URL}/vehiclePlate/${vehiclePlate}`
        );

        if (!respuestaCliente.ok) {
            throw new Error("Vehículo no encontrado");
        }

        const cliente = await respuestaCliente.json();

        // 2. Confirmar la baja
        const confirmar = confirm(
            `¿Está seguro de que desea dar de baja a ${cliente.name} ${cliente.lastname}?\n\n` +
            `También se darán de baja todas sus Reservas.`
        );

        if (!confirmar) {
            return;
        }

        // 3. Dar de baja al cliente
        const respuestaBaja = await apiFetch(
            `${CLIENTES_URL}/${cliente.idUser}/baja`,
            {
                method: "PUT"
            }
        );

        if (!respuestaBaja.ok) {
            throw new Error("No se pudo dar de baja el usuario");
        }

        alert(
            `El usuario ${cliente.name} ${cliente.lastname} ` +
            `fue dado de baja correctamente.`
        );

        // Limpiar formulario
        vehiclePlateInput.value = "";

    } catch (error) {

        console.error(error);
        alert("No se encontró un usuario con esa patente.");
    }
});