package com.ari.pestaltoke.infraestructure.adapter.out.persistence.canal_atencion;

import jakarta.persistence.*;

@Entity
@Table(name = "canal_atencion")
public class CanalAtencionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;
    @Column(nullable = false)
    private String descripcion;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
