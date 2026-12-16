package com.ari.pestaltoke.infraestructure.adapter.out.persistence.canal_atencion;

import jakarta.persistence.*;

@Entity
@Table(name = "canal_atencion")
public class CanalAtencionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String descripcion;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
