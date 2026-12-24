package com.ari.pestaltoke.application.service.asesor_canal;

import com.ari.pestaltoke.application.port.in.asesor_canal.GuardarAsesorCanalUseCase;
import com.ari.pestaltoke.application.port.out.asesor_canal.AsesorCanalRepoPort;
import com.ari.pestaltoke.domain.model.canal_atencion.Asesor_canal;
import org.springframework.stereotype.Service;

@Service
public class GuardarAsesorCanalService implements GuardarAsesorCanalUseCase {
    private final AsesorCanalRepoPort port;


    public GuardarAsesorCanalService(AsesorCanalRepoPort port) {
        this.port = port;
    }

    @Override
    public Asesor_canal guardar(Asesor_canal asesorCanal) {
        return port.guardar(asesorCanal);
    }
}
