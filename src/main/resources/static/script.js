const API_URL = "/api/clientes";

const formulario = document.getElementById("formCliente");
const panelFormulario = document.getElementById("formularioCliente");
const tabla = document.getElementById("listaClientes");

const campos = [
    "tipoDocumento", "numeroDocumento", "nombre",
    "apellido", "telefono", "correo", "direccion", "estado"
];

let clientes = [];

// MOSTRAR MENSAJES
function mostrarMensaje(texto, error = false) {
    const mensaje = document.getElementById("mensaje");

    mensaje.textContent = texto;
    mensaje.classList.toggle("error", error);
    mensaje.hidden = false;
}

// VALIDAR RESPUESTA DEL SERVIDOR
async function validarRespuesta(respuesta) {
    if (!respuesta.ok) {
        const datos = await respuesta.json().catch(() => ({}));

        throw new Error(
            datos.mensaje || "No se pudo completar la operación."
        );
    }
}

// CONSULTAR CLIENTES
async function consultarClientes() {
    try {
        const respuesta = await fetch(API_URL);

        await validarRespuesta(respuesta);

        clientes = await respuesta.json();

        mostrarClientes();

    } catch (error) {
        mostrarMensaje(error.message, true);
    }
}

// MOSTRAR CLIENTES EN LA TABLA
function mostrarClientes() {

    const busqueda = document.getElementById("buscarCliente")
        .value.toLowerCase().trim();

    tabla.replaceChildren();

    const filtrados = clientes.filter(cliente => {

        const datos = `${cliente.nombre} ${cliente.apellido}
                       ${cliente.numeroDocumento}`.toLowerCase();

        return datos.includes(busqueda);
    });

    if (filtrados.length === 0) {
        const fila = tabla.insertRow();
        const celda = fila.insertCell();

        celda.colSpan = 8;
        celda.textContent = "No se encontraron clientes.";
        return;
    }

    filtrados.forEach(cliente => {

        const fila = tabla.insertRow();

        const datos = [
            cliente.idCliente,
            cliente.tipoDocumento + " " + cliente.numeroDocumento,
            cliente.nombre + " " + cliente.apellido,
            cliente.telefono,
            cliente.correo,
            cliente.direccion,
            cliente.estado
        ];

        datos.forEach(dato => {
            const celda = fila.insertCell();
            celda.textContent = dato || "-";
        });

        const acciones = fila.insertCell();

        const botonEditar = document.createElement("button");
        botonEditar.textContent = "Editar";
        botonEditar.className = "editar";
        botonEditar.onclick = () => editarCliente(cliente);

        const botonEliminar = document.createElement("button");
        botonEliminar.textContent = "Eliminar";
        botonEliminar.className = "eliminar";
        botonEliminar.onclick = () => eliminarCliente(cliente.idCliente);

        acciones.append(botonEditar, botonEliminar);
    });
}

// ABRIR FORMULARIO DE REGISTRO
document.getElementById("nuevoCliente").onclick = function () {

    formulario.reset();

    document.getElementById("idCliente").value = "";
    document.getElementById("tituloFormulario").textContent =
        "Registrar cliente";

    panelFormulario.hidden = false;
};

// CANCELAR FORMULARIO
document.getElementById("cancelar").onclick = function () {

    formulario.reset();
    panelFormulario.hidden = true;
};

// INSERTAR O ACTUALIZAR CLIENTE
formulario.addEventListener("submit", async function (evento) {

    evento.preventDefault();

    const id = document.getElementById("idCliente").value;

    const cliente = {};

    campos.forEach(campo => {
        cliente[campo] = document.getElementById(campo).value.trim();
    });

    const botonGuardar = formulario.querySelector('[type="submit"]');

    botonGuardar.disabled = true;

    try {
        const respuesta = await fetch(
            id ? `${API_URL}/${id}` : API_URL,
            {
                method: id ? "PUT" : "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify(cliente)
            }
        );

        await validarRespuesta(respuesta);

        mostrarMensaje(
            id ? "Cliente actualizado correctamente."
               : "Cliente registrado correctamente."
        );

        formulario.reset();
        panelFormulario.hidden = true;

        await consultarClientes();

    } catch (error) {
        mostrarMensaje(error.message, true);

    } finally {
        botonGuardar.disabled = false;
    }
});

// EDITAR CLIENTE
function editarCliente(cliente) {

    document.getElementById("idCliente").value = cliente.idCliente;

    campos.forEach(campo => {
        document.getElementById(campo).value = cliente[campo] || "";
    });

    document.getElementById("tituloFormulario").textContent =
        "Editar cliente";

    panelFormulario.hidden = false;
}

// ELIMINAR CLIENTE
async function eliminarCliente(idCliente) {

    const confirmar = confirm(
        "¿Está seguro de eliminar este cliente?"
    );

    if (!confirmar) {
        return;
    }

    try {
        const respuesta = await fetch(
            `${API_URL}/${idCliente}`,
            {
                method: "DELETE"
            }
        );

        await validarRespuesta(respuesta);

        mostrarMensaje("Cliente eliminado correctamente.");

        await consultarClientes();

    } catch (error) {
        mostrarMensaje(error.message, true);
    }
}

// BUSCAR CLIENTES
document.getElementById("buscarCliente")
    .addEventListener("input", mostrarClientes);

// CARGAR CLIENTES AL INICIAR
consultarClientes();
