package com.colcable.controlador;

import com.colcable.dao.ClienteDAO;
import com.colcable.modelo.Cliente;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteDAO clienteDAO;

    public ClienteController(ClienteDAO clienteDAO) {
        this.clienteDAO = clienteDAO;
    }

    // CONSULTAR
    @GetMapping
    public List<Cliente> consultar() throws SQLException {
        return clienteDAO.consultar();
    }

    // INSERTAR
    @PostMapping
    public ResponseEntity<Cliente> insertar(
            @RequestBody Cliente cliente) throws SQLException {

        validarDatos(cliente);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(clienteDAO.insertar(cliente));
    }

    // ACTUALIZAR
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizar(
            @PathVariable("id") int id,
            @RequestBody Cliente cliente) throws SQLException {

        validarDatos(cliente);
        cliente.setIdCliente(id);

        if (clienteDAO.actualizar(cliente)) {
            return ResponseEntity.ok(cliente);
        }

        return ResponseEntity.notFound().build();
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable("id") int id) throws SQLException {

        if (clienteDAO.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    // VALIDACION DE CAMPOS OBLIGATORIOS
    private void validarDatos(Cliente cliente) {

        if (cliente.getNombre() == null ||
                cliente.getNombre().isBlank() ||
                cliente.getApellido() == null ||
                cliente.getApellido().isBlank() ||
                cliente.getTipoDocumento() == null ||
                cliente.getTipoDocumento().isBlank() ||
                cliente.getNumeroDocumento() == null ||
                cliente.getNumeroDocumento().isBlank()) {

            throw new IllegalArgumentException(
                    "Complete los campos obligatorios.");
        }
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> errorValidacion(
            IllegalArgumentException error) {

        return ResponseEntity.badRequest()
                .body(Map.of("mensaje", error.getMessage()));
    }

    @ExceptionHandler(SQLException.class)
    public ResponseEntity<Map<String, String>> errorSQL(
            SQLException error) {

        if (error.getErrorCode() == 1062) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("mensaje", "El documento ya existe."));
        }

        if (error.getErrorCode() == 1451) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("mensaje",
                        "El cliente tiene registros relacionados."));
        }

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("mensaje", "Error de base de datos."));
    }
}
