package com.ari.pestaltoke.domain.model.canal_atencion;

import lombok.Data;

@Data
public class Canal_atencion {
    private final String id;
    private final String descripcion;


    public Canal_atencion(String id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
    }

    public String getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
