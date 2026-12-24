package com.ari.pestaltoke.application.port.out.canal_atencion;

import com.ari.pestaltoke.domain.model.canal_atencion.Asesor_canal;
import com.ari.pestaltoke.domain.model.canal_atencion.Canal_atencion;

import java.util.List;

public interface CanalRepositoryPort {
    Canal_atencion guardar(Canal_atencion canalAtencion);
    List<Canal_atencion> listarPorAsesorCanales(Long codigoAsesor);

}
