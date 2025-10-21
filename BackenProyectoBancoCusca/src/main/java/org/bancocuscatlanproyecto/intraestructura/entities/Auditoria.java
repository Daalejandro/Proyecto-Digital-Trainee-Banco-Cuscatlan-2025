package org.bancocuscatlanproyecto.intraestructura.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Embeddable
public class Auditoria {

    @Column(name ="fecha_creacion")
    private LocalDateTime fechaCreacion;
    @Column(name = "fecha_modificacion")
    private LocalDateTime fechaModificacion;

    @PrePersist
    public void PrePersist(){
        this.fechaCreacion = LocalDateTime.now();
    }
    @PreUpdate
    public void PreUpdate(){
        fechaModificacion = LocalDateTime.now();
    }

//    public LocalDateTime getFechaCreacion() {
//        return fechaCreacion;
//    }
//
//    public void setFechaCreacion(LocalDateTime fechaCreacion) {
//        this.fechaCreacion = fechaCreacion;
//    }
//
//    public LocalDateTime getFechaModificacion() {
//        return fechaModificacion;
//    }
//
//    public void setFechaModificacion(LocalDateTime fechaModificacion) {
//        this.fechaModificacion = fechaModificacion;
//    }
}
