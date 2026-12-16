package com.ari.pestaltoke.domain.model.canal_atencion;

import lombok.Data;

@Data
public class Canal_atencion {
    private final Long id;
    private final String descripcion;


    public Canal_atencion(Long id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
    }

    public Long getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
