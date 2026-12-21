package com.colcable.configuracion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ConexionBD {

    @Value("${colcable.db.url}")
    private String url;

    @Value("${colcable.db.usuario}")
    private String usuario;

    @Value("${colcable.db.contrasena}")
    private String contrasena;

    public Connection conectar() throws SQLException {
        return DriverManager.getConnection(
            url, usuario, contrasena
        );
    }
}