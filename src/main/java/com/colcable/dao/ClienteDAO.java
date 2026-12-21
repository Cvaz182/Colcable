package com.colcable.dao;

import com.colcable.configuracion.ConexionBD;
import com.colcable.modelo.Cliente;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ClienteDAO {

    private final ConexionBD conexionBD;

    public ClienteDAO(ConexionBD conexionBD) {
        this.conexionBD = conexionBD;
    }

    // INSERTAR CLIENTE
    public Cliente insertar(Cliente cliente) throws SQLException {

        String sql = "INSERT INTO cliente " +
                "(tipo_documento, numero_documento, nombre, apellido, " +
                "telefono, correo, direccion, estado) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexion = conexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            asignarDatos(sentencia, cliente);
            sentencia.executeUpdate();

            try (ResultSet resultado = sentencia.getGeneratedKeys()) {
                if (resultado.next()) {
                    cliente.setIdCliente(resultado.getInt(1));
                }
            }

            return cliente;
        }
    }

    // CONSULTAR CLIENTES
    public List<Cliente> consultar() throws SQLException {

        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT * FROM cliente ORDER BY id_cliente";

        try (Connection conexion = conexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                Cliente cliente = new Cliente();

                cliente.setIdCliente(resultado.getInt("id_cliente"));
                cliente.setTipoDocumento(resultado.getString("tipo_documento"));
                cliente.setNumeroDocumento(resultado.getString("numero_documento"));
                cliente.setNombre(resultado.getString("nombre"));
                cliente.setApellido(resultado.getString("apellido"));
                cliente.setTelefono(resultado.getString("telefono"));
                cliente.setCorreo(resultado.getString("correo"));
                cliente.setDireccion(resultado.getString("direccion"));
                cliente.setEstado(resultado.getString("estado"));

                clientes.add(cliente);
            }
        }

        return clientes;
    }

    // ACTUALIZAR CLIENTE
    public boolean actualizar(Cliente cliente) throws SQLException {

        String sql = "UPDATE cliente SET " +
                "tipo_documento = ?, numero_documento = ?, " +
                "nombre = ?, apellido = ?, telefono = ?, " +
                "correo = ?, direccion = ?, estado = ? " +
                "WHERE id_cliente = ?";

        try (Connection conexion = conexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            asignarDatos(sentencia, cliente);
            sentencia.setInt(9, cliente.getIdCliente());

            return sentencia.executeUpdate() > 0;
        }
    }

    // ELIMINAR CLIENTE
    public boolean eliminar(int idCliente) throws SQLException {

        String sql = "DELETE FROM cliente WHERE id_cliente = ?";

        try (Connection conexion = conexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idCliente);

            return sentencia.executeUpdate() > 0;
        }
    }

    // ASIGNAR LOS DATOS A LA CONSULTA SQL
    private void asignarDatos(PreparedStatement sentencia, 
                              Cliente cliente) throws SQLException {

        sentencia.setString(1, cliente.getTipoDocumento());
        sentencia.setString(2, cliente.getNumeroDocumento());
        sentencia.setString(3, cliente.getNombre());
        sentencia.setString(4, cliente.getApellido());
        sentencia.setString(5, cliente.getTelefono());
        sentencia.setString(6, cliente.getCorreo());
        sentencia.setString(7, cliente.getDireccion());
        sentencia.setString(8, cliente.getEstado());
    }
}
