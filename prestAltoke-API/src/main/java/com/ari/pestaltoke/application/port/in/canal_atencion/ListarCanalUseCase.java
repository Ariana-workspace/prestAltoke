package com.ari.pestaltoke.application.port.in.canal_atencion;

import com.ari.pestaltoke.domain.model.canal_atencion.Canal_atencion;

import java.util.List;

public interface ListarCanalUseCase {
    List<Canal_atencion> listarPorAsesorCanales(String codigoAsesor);
}
