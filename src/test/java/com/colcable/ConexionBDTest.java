package com.colcable;

import com.colcable.configuracion.ConexionBD;
import java.sql.Connection;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class ConexionBDTest {

    @Autowired
    private ConexionBD conexionBD;

    @Test
    void probarConexion() throws Exception {
        try (Connection conexion = conexionBD.conectar()) {

            assertTrue(conexion.isValid(5));

            System.out.println("Conexión JDBC exitosa a COLCABLE");
        }
    }
}
