package com.colcable.configuracion;

import com.colcable.controlador.ClienteServlet;
import com.colcable.dao.ClienteDAO;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServletConfig {

    @Bean
    public ServletRegistrationBean<ClienteServlet> registrarServlet(
            ClienteDAO clienteDAO) {

        return new ServletRegistrationBean<>(
                new ClienteServlet(clienteDAO), "/clientes");
    }
}
