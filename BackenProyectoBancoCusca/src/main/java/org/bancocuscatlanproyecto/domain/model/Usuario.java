package org.bancocuscatlanproyecto.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Usuario {

        private Integer id;
        private String usuario;
        private String nombre;
        private String apellido;
        private String email;
        private String direccion;
        private String telefono;
        private String contrasenia;
        private UserType userType;
        private LocalDate fechacreado;
        private LocalDate fechaactualizacion;



}
