import { CLIENTES_URL, RESERVA_URL, PARKING_URL, apiFetch, protegerPagina } from './config.js';

protegerPagina();

let clienteActual = null;

// ---------- ELEMENTOS ----------
const vehiclePlateInput = document.getElementById("vehiclePlate");
const btnBuscar = document.getElementById("btnBuscar");
const datosCliente = document.getElementById("datosCliente");
const formularioReserve = document.getElementById("formularioReserve");
const btnCrearReserva = document.getElementById("btnCrearReserva");
const checkInInput = document.getElementById("checkIn");
const checkOutInput = document.getElementById("checkOut");
const parkingSelect = document.getElementById("parking");

// ---------- BUSCAR CLIENTE ----------
async function buscarCliente() {
    const vehiclePlate = vehiclePlateInput.value.trim();
    if (vehiclePlate === "") {
        alert("Ingrese una patente");
        return;
    }

    try {
        const response = await apiFetch(
            `${CLIENTES_URL}/vehiclePlate/${encodeURIComponent(vehiclePlate)}`
        );
        if (!response.ok) {
            throw new Error("Cliente no encontrado");
        }

        const cliente = await response.json();
        clienteActual = cliente;

        // Los nombres de los campos salen de la entidad User (Java)
        document.getElementById("nombreCliente").textContent = cliente.name;
        document.getElementById("apellidoCliente").textContent = cliente.lastname;
        document.getElementById("celularCliente").textContent = cliente.phone;
        document.getElementById("vehiclePlateCliente").textContent = cliente.vehiclePlate;
        document.getElementById("estadoCliente").textContent =
            cliente.activo ? "Activo" : "Dado de baja";

        datosCliente.style.display = "block";

        if (!cliente.activo) {
            formularioReserve.style.display = "none";
            alert("Este cliente está dado de baja y no puede hacer reservas");
            return;
        }

        formularioReserve.style.display = "block";

        ponerFechaActual();
    } catch (error) {
        console.error(error);
        alert("No se encontró ningún cliente con esa patente");
    }
}

// ---------- FECHA Y HORA ACTUAL ----------
function ponerFechaActual() {
    const hoy = new Date();
    const anio = hoy.getFullYear();
    const mes = String(hoy.getMonth() + 1).padStart(2, "0");
    const dia = String(hoy.getDate()).padStart(2, "0");
    const hora = String(hoy.getHours()).padStart(2, "0");
    const minuto = String(hoy.getMinutes()).padStart(2, "0");
    // datetime-local espera "YYYY-MM-DDTHH:mm"
    checkInInput.value = `${anio}-${mes}-${dia}T${hora}:${minuto}`;
}

// ---------- CARGAR PARKING DISPONIBLES ----------
async function cargarParkingsDisponibles() {
    parkingSelect.innerHTML = '<option value="">Seleccione fechas primero</option>';

    const checkIn = checkInInput.value;
    const checkOut = checkOutInput.value;
    if (!checkIn || !checkOut) return;

    if (checkOut < checkIn) {
        alert("El check-out no puede ser anterior al check-in");
        return;
    }

    const params = new URLSearchParams({
        checkIn: checkIn,   // ya viene como "2026-09-30T14:30"
        checkOut: checkOut
    });

    try {
        const response = await apiFetch(`${PARKING_URL}/available?${params}`);
        if (!response.ok) {
            throw new Error("Error al traer los parking");
        }

        const parkings = await response.json();

        parkingSelect.innerHTML = "";
        if (parkings.length === 0) {
            parkingSelect.innerHTML = '<option value="">No hay parking disponibles</option>';
            return;
        }

        parkingSelect.innerHTML = '<option value="">Seleccione</option>';
        parkings.forEach(p => {
            const option = document.createElement("option");
            option.value = p.idParking;
            option.textContent = `Parking #${p.idParking}`;
            parkingSelect.appendChild(option);
        });
    } catch (error) {
        console.error(error);
        alert("No se pudieron cargar los parking disponibles");
    }
}

// ---------- CREAR RESERVA ----------
async function crearReserva() {
    if (!clienteActual) {
        alert("Primero busque un cliente");
        return;
    }

    const parkingId = parkingSelect.value;
    const checkIn = checkInInput.value;
    const checkOut = checkOutInput.value;

    if (checkIn === "" || checkOut === "") {
        alert("Seleccione check-in y check-out");
        return;
    }
    if (parkingId === "") {
        alert("Seleccione un parking");
        return;
    }

    // Mismo formato que ReserveDTO: user y parking como objetos
    const reserve = {
        user: { idUser: clienteActual.idUser },
        parking: { idParking: Number(parkingId) },
        checkIn: checkIn,   // "2026-09-30T14:30"
        checkOut: checkOut
    };

    console.log("Reserva que voy a enviar:", reserve);

    try {
        const response = await apiFetch(`${RESERVA_URL}/createReserve`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(reserve)
        });

        if (!response.ok) {
            throw new Error("Error al crear la reserva");
        }

        const nuevaReserva = await response.json();
        console.log("Reserva creada:", nuevaReserva);
        alert("Reserva creada correctamente");

        const otra = confirm("¿Desea crear otra reserva para este cliente?");
        if (otra) {
            ponerFechaActual();
            checkOutInput.value = "";
            parkingSelect.innerHTML = '<option value="">Seleccione fechas primero</option>';
        } else {
            limpiarFormulario();
        }
    } catch (error) {
        console.error(error);
        alert("No se pudo crear la reserva");
    }
}

// ---------- LIMPIAR ----------
function limpiarFormulario() {
    clienteActual = null;
    vehiclePlateInput.value = "";
    checkInInput.value = "";
    checkOutInput.value = "";
    parkingSelect.innerHTML = '<option value="">Seleccione fechas primero</option>';
    datosCliente.style.display = "none";
    formularioReserve.style.display = "none";
}

// ---------- EVENTOS ----------
btnBuscar.addEventListener("click", buscarCliente);
btnCrearReserva.addEventListener("click", crearReserva);
checkInInput.addEventListener("change", cargarParkingsDisponibles);
checkOutInput.addEventListener("change", cargarParkingsDisponibles);