package org.bancocuscatlanproyecto.intraestructura.entities;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name ="estado_repuesto")
@Data
@NoArgsConstructor
public class EstadoRepuestoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;

   @Embedded
   private Auditoria auditoria;


   public EstadoRepuestoEntity(String nombre, Auditoria auditoria) {
       this.nombre = nombre;
       this.auditoria = auditoria;
   }
}
