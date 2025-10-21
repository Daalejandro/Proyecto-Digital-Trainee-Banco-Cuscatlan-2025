package org.bancocuscatlanproyecto.intraestructura.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "productos")
@Data
@NoArgsConstructor
public class ProductoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nombre;

    @NotBlank
    @Column(unique=true)
    private String codigo;
    private String descripcion;
    private String imagenurl;
    private BigDecimal precio;

    @Embedded
    private Auditoria auditoria;

    @ManyToOne
    private UsuarioEntity usuarioEntity;            //Relaciones entre tablas

    @ManyToOne
    private CategoriaEntity categoriaEntity;

    @ManyToOne
    private EstadoRepuestoEntity estadoRepuestoEntity;



}
