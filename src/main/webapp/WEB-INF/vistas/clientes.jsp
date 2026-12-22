<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>COLCABLE - Gestión de clientes</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles.css">
</head>

<body>

    <aside class="menu-lateral">
        <h2>COLCABLE</h2>
        <nav>
            <a href="${pageContext.request.contextPath}/clientes"
               class="activo">Clientes</a>
        </nav>
    </aside>

    <main class="contenido">

        <header>
            <div>
                <h1>Gestión de clientes</h1>
                <p>Administración de clientes de COLCABLE.</p>
            </div>
        </header>

        <c:if test="${not empty error}">
            <p id="mensaje" class="error">
                <c:out value="${error}"/>
            </p>
        </c:if>

        <section class="panel">

            <h2>
                ${empty clienteFormulario ? 'Registrar cliente' : 'Editar cliente'}
            </h2>

            <form action="${pageContext.request.contextPath}/clientes"
                  method="post">

                <input type="hidden" name="accion"
                       value="${empty clienteFormulario ? 'registrar' : 'actualizar'}">

                <input type="hidden" name="idCliente"
                       value="${clienteFormulario.idCliente}">

                <div class="campos">

                    <div>
                        <label>Tipo de documento</label>
                        <select name="tipoDocumento" required>
                            <option value="">Seleccionar</option>
                            <c:forEach var="tipo" items="CC,CE,NIT,TI,PAS">
                                <option value="${tipo}"
                                    ${clienteFormulario.tipoDocumento == tipo ? 'selected' : ''}>
                                    ${tipo}
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <div>
                        <label>Número de documento</label>
                        <input type="text" name="numeroDocumento"
                               value="<c:out value='${clienteFormulario.numeroDocumento}'/>"
                               maxlength="20" required>
                    </div>

                    <div>
                        <label>Nombres</label>
                        <input type="text" name="nombre"
                               value="<c:out value='${clienteFormulario.nombre}'/>"
                               maxlength="100" required>
                    </div>

                    <div>
                        <label>Apellidos</label>
                        <input type="text" name="apellido"
                               value="<c:out value='${clienteFormulario.apellido}'/>"
                               maxlength="100" required>
                    </div>

                    <div>
                        <label>Teléfono</label>
                        <input type="tel" name="telefono"
                               value="<c:out value='${clienteFormulario.telefono}'/>"
                               maxlength="15">
                    </div>

                    <div>
                        <label>Correo electrónico</label>
                        <input type="email" name="correo"
                               value="<c:out value='${clienteFormulario.correo}'/>"
                               maxlength="100">
                    </div>

                    <div>
                        <label>Dirección</label>
                        <input type="text" name="direccion"
                               value="<c:out value='${clienteFormulario.direccion}'/>"
                               maxlength="150">
                    </div>

                    <div>
                        <label>Estado</label>
                        <select name="estado">
                            <option value="Activo"
                                ${clienteFormulario.estado == 'Activo' ? 'selected' : ''}>
                                Activo
                            </option>
                            <option value="Inactivo"
                                ${clienteFormulario.estado == 'Inactivo' ? 'selected' : ''}>
                                Inactivo
                            </option>
                        </select>
                    </div>

                </div>

                <div class="acciones-formulario">
                    <button type="submit">Guardar cliente</button>
                    <a href="${pageContext.request.contextPath}/clientes">
                        Cancelar
                    </a>
                </div>

            </form>

        </section>

        <section class="panel">

            <h2>Listado de clientes</h2>

            <div class="tabla-contenedor">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Documento</th>
                            <th>Nombre</th>
                            <th>Teléfono</th>
                            <th>Correo</th>
                            <th>Dirección</th>
                            <th>Estado</th>
                            <th>Acciones</th>
                        </tr>
                    </thead>

                    <tbody>
                        <c:forEach var="cliente" items="${clientes}">
                            <tr>
                                <td>${cliente.idCliente}</td>
                                <td>
                                    <c:out value="${cliente.tipoDocumento}"/>
                                    <c:out value="${cliente.numeroDocumento}"/>
                                </td>
                                <td>
                                    <c:out value="${cliente.nombre}"/>
                                    <c:out value="${cliente.apellido}"/>
                                </td>
                                <td><c:out value="${cliente.telefono}"/></td>
                                <td><c:out value="${cliente.correo}"/></td>
                                <td><c:out value="${cliente.direccion}"/></td>
                                <td><c:out value="${cliente.estado}"/></td>
                                <td>

                                    <form action="${pageContext.request.contextPath}/clientes"
                                          method="get">

                                        <input type="hidden" name="editar"
                                               value="${cliente.idCliente}">

                                        <button type="submit" class="editar">
                                            Editar
                                        </button>
                                    </form>

                                    <form action="${pageContext.request.contextPath}/clientes"
                                          method="post"
                                          onsubmit="return confirm('¿Eliminar este cliente?');">

                                        <input type="hidden" name="accion"
                                               value="eliminar">

                                        <input type="hidden" name="idCliente"
                                               value="${cliente.idCliente}">

                                        <button type="submit" class="eliminar">
                                            Eliminar
                                        </button>
                                    </form>

                                </td>
                            </tr>
                        </c:forEach>

                        <c:if test="${empty clientes}">
                            <tr>
                                <td colspan="8">No hay clientes registrados.</td>
                            </tr>
                        </c:if>
                    </tbody>
                </table>
            </div>

        </section>

    </main>

</body>
</html>