package org.bancocuscatlanproyecto.intraestructura.entities;

import jakarta.persistence.*;
import lombok.Data;
import org.bancocuscatlanproyecto.domain.model.Producto;

import java.math.BigDecimal;

@Data
@Entity
@Table(name="orden_productos")
public class OrdenProductoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private BigDecimal cantidad;
    private BigDecimal precio;

    @ManyToOne
    private ProductoEntity productId;


    @ManyToOne
    private OrdenEntity ordenEntity;

}
