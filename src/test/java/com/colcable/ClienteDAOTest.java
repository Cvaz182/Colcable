package com.colcable;

import com.colcable.dao.ClienteDAO;
import com.colcable.modelo.Cliente;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ClienteDAOTest {

    @Autowired
    private ClienteDAO clienteDAO;

    @Test
    void probarCRUD() throws Exception {

        Cliente cliente = new Cliente();

        cliente.setTipoDocumento("CC");
        cliente.setNumeroDocumento("PRUEBA" +
                UUID.randomUUID().toString().substring(0, 12));
        cliente.setNombre("Carlos");
        cliente.setApellido("Prueba");
        cliente.setTelefono("3001234567");
        cliente.setCorreo("prueba@example.test");
        cliente.setDireccion("Direccion de prueba");
        cliente.setEstado("Activo");

        // PRUEBA DE INSERCION
        clienteDAO.insertar(cliente);
        int idCliente = cliente.getIdCliente();

        assertTrue(idCliente > 0);

        try {
            System.out.println("INSERTAR: Exitoso");

            // PRUEBA DE CONSULTA
            assertTrue(clienteDAO.consultar().stream()
                    .anyMatch(c -> c.getIdCliente() == idCliente));

            System.out.println("CONSULTAR: Exitoso");

            // PRUEBA DE ACTUALIZACION
            cliente.setNombre("Carlos Actualizado");
            assertTrue(clienteDAO.actualizar(cliente));

            assertTrue(clienteDAO.consultar().stream()
                    .anyMatch(c -> c.getIdCliente() == idCliente
                    && c.getNombre().equals("Carlos Actualizado")));

            System.out.println("ACTUALIZAR: Exitoso");

            // PRUEBA DE ELIMINACION
            assertTrue(clienteDAO.eliminar(idCliente));

            assertFalse(clienteDAO.consultar().stream()
                    .anyMatch(c -> c.getIdCliente() == idCliente));

            System.out.println("ELIMINAR: Exitoso");

        } finally {
            // Limpieza del registro ficticio de prueba
            clienteDAO.eliminar(idCliente);
        }
    }
}
