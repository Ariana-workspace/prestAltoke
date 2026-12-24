package com.ari.pestaltoke.domain.model.canal_atencion;

import lombok.Data;

@Data
public class Asesor_canal {
    private final Long id;
    private final Long codigo_asesor;
    private final Long canal_id;

    public Asesor_canal(Long id, Long codigo_asesor, Long canal_id) {
        this.id = id;
        this.codigo_asesor = codigo_asesor;
        this.canal_id = canal_id;
    }

    public Long getId() {
        return id;
    }
}
