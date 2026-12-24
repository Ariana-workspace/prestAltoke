package com.ari.pestaltoke.infraestructure.adapter.out.persistence.asesor_canal;

import com.ari.pestaltoke.application.port.out.asesor_canal.AsesorCanalRepoPort;
import com.ari.pestaltoke.domain.model.canal_atencion.Asesor_canal;
import org.springframework.stereotype.Component;

@Component
public class AsesorCanalAdapter implements AsesorCanalRepoPort {
    private final AsesorJpaRepository repo;

    public AsesorCanalAdapter(AsesorJpaRepository repo) {
        this.repo = repo;
    }


    @Override
    public Asesor_canal guardar(Asesor_canal asesorCanal) {
        AsesorCanalEntity a = new AsesorCanalEntity();
        a.setCanal_id(asesorCanal.getCanal_id());
        a.setCodigoAsesor(asesorCanal.getCodigo_asesor());

        return aDominio(repo.save(a));
    }

    private Asesor_canal aDominio(AsesorCanalEntity asesorCanal){
        return new Asesor_canal(
                asesorCanal.getId(),
                asesorCanal.getCodigoAsesor(),
                asesorCanal.getCanal_id()
        );
    }
}
