package org.bancocuscatlanproyecto.intraestructura.entities;

import jakarta.persistence.*;
import lombok.Data;
import org.bancocuscatlanproyecto.domain.model.EstadoOrden;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orden")
@Data
public class OrdenEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @CreationTimestamp
    private LocalDateTime fechaOrdeCreada;

    @Enumerated(value=EnumType.STRING)
    private EstadoOrden estadoOrden;

    @ManyToOne
    private UsuarioEntity usuarioEntity;

    @OneToMany(mappedBy = "ordenEntity", cascade = CascadeType.PERSIST)
    private List<OrdenProductoEntity> ordenProductos;



}
