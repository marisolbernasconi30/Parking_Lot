import {  CLIENTES_URL, RESERVA_URL} from './config.js';

let clienteActual = null;

// ELEMENTOS
const vehiclePlateInput = document.getElementById("vehiclePlate");
const btnBuscar = document.getElementById("btnBuscar");
const datosCliente = document.getElementById("datosCliente");
const formularioReserve = document.getElementById(  "formularioReserve");
const btnCrearReserve = document.getElementById( "btnCrearReserve" );

// BUSCAR CLIENTE

async function buscarCliente() {

    const vehiclePlate = vehiclePlateInput.value.trim();
    if (vehiclePlate === "") {
        alert("Ingrese un vehiclePlate");
        return;
    }
    try {
        const response = await fetch(
            `${CLIENTES_URL}/vehiclePlate/${vehiclePlate}`
        );

        if (!response.ok) {
            throw new Error(
                "Cliente no encontrado"
            );
        }

        const cliente = await response.json();
        clienteActual = cliente;

        document.getElementById(   "nombreCliente" ).textContent = cliente.nombre;
        document.getElementById( "apellidoCliente" ).textContent = cliente.apellido;
        document.getElementById(  "vehiclePlate" ).textContent = cliente.vehiclePlate;
        datosCliente.style.display =  "block";
        formularioReserve.style.display = "block";

        ponerFechaActual();


    } catch (error) {
        console.error(error);
        alert( "No se encontró ningún cliente con esa patente" );
    }
}

// FECHA ACTUAL

function ponerFechaActual() {
    const hoy = new Date();
    const año = hoy.getFullYear();
    const mes = String(  hoy.getMonth() + 1 ).padStart(2, "0");
    const dia = String(  hoy.getDate() ).padStart(2, "0");
    document.getElementById(  "fechaInicio").value =  `${año}-${mes}-${dia}`;
}

// CREAR Reserva

async function crearReserve() {

    if (!clienteActual) {
        alert("Primero busque un cliente");
        return;
    }

    const parking =  document.getElementById(  "parking" ).value;

    const fechaInicio = document.getElementById( "fechaInicio"  ).value;
    if (parking === "") {
        alert(  "Seleccione un parking" );
        return;
    }

    if (fechaInicio === "") {

        alert( "Seleccione una fecha de inicio");
        return;
    }

    const Reserve = {
        clienteId: clienteActual.id,
        parking:  parking,
        fechaInicio:  fechaInicio
    };

    console.log( "Reserva que voy a enviar:", Reserve );

    try {

        const response =
            await fetch(
                RESERVA_URL,
                {
                    method: "POST",
                    headers: {
                        "Content-Type":
                            "application/json"
                    },
                    body:
                        JSON.stringify(
                            Reserve
                        )
                }
            );

        if (!response.ok) {
            throw new Error(  "Error al crear Reserva"  );
        }

        const nuevaReserve = await response.json();
        console.log( "Reserva creada:", nuevaReserve );

        alert(
            "Reserva creada correctamente"
        );

        // PREGUNTAR SI QUIERE OTRA

        const otra =
            confirm( "¿Desea crear otra Reserva para este cliente?" );

        if (otra) {

            // Limpiamos solamente el formulario
            document.getElementById(  "parking"  ).value = "";
            ponerFechaActual();

        } else {

            // Volvemos a limpiar todo
            limpiarFormulario();

        }

    } catch (error) {
        console.error(error);
        alert(  "No se pudo crear la Reserva" );
    }
}

// LIMPIAR

function limpiarFormulario() {

    clienteActual = null;
    vehiclePlateInput.value = "";
    document.getElementById(  "parking" ).value = "";
    document.getElementById( "fechaInicio" ).value = "";
    datosCliente.style.display = "none";
    formularioReserve.style.display = "none";
}

// EVENTOS

btnBuscar.addEventListener( "click", buscarCliente);
btnCrearReserve.addEventListener( "click", crearReserve);