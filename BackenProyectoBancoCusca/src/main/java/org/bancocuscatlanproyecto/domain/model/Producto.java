package org.bancocuscatlanproyecto.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Producto {
    private Integer id;
    private String nombre;
    private String codigo;
    private String descripcion;
    private String imagenurl;
    private BigDecimal precio;
    private LocalDate fechaCreacion;
    private LocalDate fechaModificacion;
    private Integer userId;
    private Integer idCategoria;
    private String nombreCategoria;
    private Integer idEstadoRepuesto;
}
