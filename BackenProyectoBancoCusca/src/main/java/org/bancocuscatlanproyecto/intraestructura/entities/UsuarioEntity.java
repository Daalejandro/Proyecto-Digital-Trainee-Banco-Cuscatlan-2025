package org.bancocuscatlanproyecto.intraestructura.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bancocuscatlanproyecto.domain.model.UserType;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;

@Entity
@Table(name="usuarios")
@Data
@NoArgsConstructor
public class UsuarioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String usuario;
    private String nombre;
    private String apellido;

    @NotBlank
    @Column(unique=true)
    private String email;

    private String direccion;
    private String telefono;
    private String contrasenia;

    @Enumerated(value=EnumType.STRING)
    private UserType userType;

    @CreationTimestamp
    private LocalDate fechacreado;
    @UpdateTimestamp
    private LocalDate fechaactualizacion;

}
