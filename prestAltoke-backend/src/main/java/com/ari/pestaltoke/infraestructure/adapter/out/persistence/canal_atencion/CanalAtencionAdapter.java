package com.ari.pestaltoke.infraestructure.adapter.out.persistence.canal_atencion;

import com.ari.pestaltoke.application.port.out.canal_atencion.CanalRepositoryPort;
import com.ari.pestaltoke.domain.model.canal_atencion.Canal_atencion;
import com.ari.pestaltoke.domain.model.lead.Lead;
import com.ari.pestaltoke.infraestructure.adapter.out.persistence.lead.LeadEntity;

import java.util.List;

public class CanalAtencionAdapter implements CanalRepositoryPort {
    private final CanalJpaRepository canalJpaRepository;

    public CanalAtencionAdapter(CanalJpaRepository canalJpaRepository) {
        this.canalJpaRepository = canalJpaRepository;
    }

    @Override
    public Canal_atencion guardar(Canal_atencion canalAtencion) {
        CanalAtencionEntity c = new CanalAtencionEntity();
        c.setDescripcion(canalAtencion.getDescripcion());
        return aDominio(canalJpaRepository.save(c));
    }

    @Override
    public List<Canal_atencion> listarPorAsesor(Long id) {
        return canalJpaRepository.findAll()
                .stream()
                .map(this::aDominio)
                .toList();
    }

    private Canal_atencion aDominio(CanalAtencionEntity canal){
        return new Canal_atencion(
                canal.getId(),
                canal.getDescripcion()
        );
    }
}
