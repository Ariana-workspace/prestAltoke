package com.ari.pestaltoke.application.service.canal_atencion;

import com.ari.pestaltoke.application.port.in.canal_atencion.ListarCanalUseCase;
import com.ari.pestaltoke.application.port.out.canal_atencion.CanalRepositoryPort;
import com.ari.pestaltoke.domain.model.canal_atencion.Canal_atencion;

import java.util.List;

public class ListarCanalService implements ListarCanalUseCase {
    private final CanalRepositoryPort port;

    public ListarCanalService(CanalRepositoryPort port) {
        this.port = port;
    }


    @Override
    public List<Canal_atencion> listarPorAsesorCanales(String codigoAsesor) {
        return port.listarPorAsesorCanales(codigoAsesor);
    }
}
