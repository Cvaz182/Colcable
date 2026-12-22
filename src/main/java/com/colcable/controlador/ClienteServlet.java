package com.colcable.controlador;

import com.colcable.dao.ClienteDAO;
import com.colcable.modelo.Cliente;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class ClienteServlet extends HttpServlet {

    private final ClienteDAO clienteDAO;

    public ClienteServlet(ClienteDAO clienteDAO) {
        this.clienteDAO = clienteDAO;
    }

    // GET: consultar clientes
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            List<Cliente> clientes = clienteDAO.consultar();
            request.setAttribute("clientes", clientes);

            String editar = request.getParameter("editar");

            if (editar != null) {
                int id = Integer.parseInt(editar);

                for (Cliente cliente : clientes) {
                    if (cliente.getIdCliente() == id) {
                        request.setAttribute("clienteFormulario", cliente);
                        break;
                    }
                }
            }

            request.getRequestDispatcher("/WEB-INF/vistas/clientes.jsp")
                    .forward(request, response);

        } catch (NumberFormatException e) {
            response.sendError(400, "Identificador incorrecto");
        } catch (SQLException e) {
            throw new ServletException("Error al consultar clientes", e);
        }
    }

    // POST: registrar, actualizar y eliminar clientes
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");

        try {
            if ("eliminar".equals(accion)) {

                int id = Integer.parseInt(
                        request.getParameter("idCliente"));

                clienteDAO.eliminar(id);

            } else if ("registrar".equals(accion)
                    || "actualizar".equals(accion)) {

                Cliente cliente = new Cliente();

                cliente.setTipoDocumento(request.getParameter("tipoDocumento"));
                cliente.setNumeroDocumento(request.getParameter("numeroDocumento"));
                cliente.setNombre(request.getParameter("nombre"));
                cliente.setApellido(request.getParameter("apellido"));
                cliente.setTelefono(request.getParameter("telefono"));
                cliente.setCorreo(request.getParameter("correo"));
                cliente.setDireccion(request.getParameter("direccion"));
                cliente.setEstado(request.getParameter("estado"));

                if ("registrar".equals(accion)) {

                    clienteDAO.insertar(cliente);

                } else {

                    cliente.setIdCliente(Integer.parseInt(
                            request.getParameter("idCliente")));

                    clienteDAO.actualizar(cliente);
                }

            } else {
                response.sendError(400, "Acción no válida");
                return;
            }

            response.sendRedirect(request.getContextPath() + "/clientes");

        } catch (NumberFormatException e) {
            response.sendError(400, "Identificador incorrecto");

        } catch (SQLException e) {

            request.setAttribute("error",
                    "No fue posible guardar los cambios. Verifique los datos.");

            doGet(request, response);
        }
    }
}
