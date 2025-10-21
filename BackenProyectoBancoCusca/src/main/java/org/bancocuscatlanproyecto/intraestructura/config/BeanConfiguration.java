package org.bancocuscatlanproyecto.intraestructura.config;

import org.bancocuscatlanproyecto.aplication.*;
import org.bancocuscatlanproyecto.domain.port.*;
import org.bancocuscatlanproyecto.intraestructura.validation.ProductValidator;
import org.bancocuscatlanproyecto.intraestructura.validation.UsuarioValidator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;

@Configuration  //Clase de configuracion
public class BeanConfiguration {

    @Bean
    public UsuarioServicio userService(IUsuarioServicio userServicio,UsuarioValidator usuarioValidator) {
        return new UsuarioServicio(userServicio,usuarioValidator);
    }

    @Bean
    public CategoriaServicio categoriaService(ICategoriaServicio categoriaServicio) {
        return new CategoriaServicio(categoriaServicio);
    }

    @Bean
    public EstadoRepuestoServicio estadoRepuestoService(IEstadoRepuestoServicio estadoRepuestoServicio) {
        return new EstadoRepuestoServicio(estadoRepuestoServicio);
    }

    @Bean
    public ProductoServicio productoService(IProductoServicio productoServicio, ProductValidator productValidator,InventarioServicio inventarioServicio) {
        return new ProductoServicio(productoServicio,productValidator,inventarioServicio);
    }

    @Bean
    public OrdenServicio ordenService(IOrdenServicio ordenServicio,InventarioServicio inventarioServicio) {
        return new OrdenServicio(ordenServicio,inventarioServicio);
    }

    @Bean
    public RegistrationService registrationService(IUsuarioServicio usuarioServicio, UsuarioValidator usuarioValidator){
        return new RegistrationService(usuarioServicio,usuarioValidator);
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

}
