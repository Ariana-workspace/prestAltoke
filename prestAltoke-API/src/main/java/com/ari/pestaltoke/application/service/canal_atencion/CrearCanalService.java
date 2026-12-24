package com.ari.pestaltoke.application.service.canal_atencion;

import com.ari.pestaltoke.application.port.in.canal_atencion.CrearCanalUseCase;
import com.ari.pestaltoke.application.port.out.canal_atencion.CanalRepositoryPort;
import com.ari.pestaltoke.domain.model.canal_atencion.Canal_atencion;
import org.springframework.stereotype.Service;

@Service
public class CrearCanalService implements CrearCanalUseCase {

    private final CanalRepositoryPort port;

    public CrearCanalService(CanalRepositoryPort port) {
        this.port = port;
    }

    @Override
    public Canal_atencion crearCanal(Canal_atencion canalAtencion) {
        return port.guardar(canalAtencion);
    }
}
