package com.ari.pestaltoke.infraestructure.adapter.out.persistence.asesor_canal;

import jakarta.persistence.*;

@Table(name = "asesorCanal")
@Entity
public class AsesorCanalEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long codigoAsesor;

    @Column(nullable = false)
    private Long canal_id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCodigoAsesor() {
        return codigoAsesor;
    }

    public void setCodigoAsesor(Long codigoAsesor) {
        this.codigoAsesor = codigoAsesor;
    }

    public Long getCanal_id() {
        return canal_id;
    }

    public void setCanal_id(Long canal_id) {
        this.canal_id = canal_id;
    }
}
