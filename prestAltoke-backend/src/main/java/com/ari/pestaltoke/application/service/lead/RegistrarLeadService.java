package com.ari.pestaltoke.application.service.lead;

import com.ari.pestaltoke.application.port.in.lead.RegistrarLeadUseCase;
import com.ari.pestaltoke.application.port.out.lead.LeadRepositoryPort;
import com.ari.pestaltoke.domain.model.canal_atencion.Canal_atencion;
import com.ari.pestaltoke.domain.model.lead.Lead;
import org.springframework.stereotype.Service;

@Service
public class RegistrarLeadService implements RegistrarLeadUseCase {
    private final LeadRepositoryPort repo;

    public RegistrarLeadService(LeadRepositoryPort repo) {
        this.repo = repo;
    }

    @Override
    public Lead crearLead(String correo, String dni, String celular, Long asesorId, Canal_atencion canalAtencion) {
        if(repo.existePorCorreo(correo)){
            throw new RuntimeException("Este correo ya existe");
        }
        Lead nuevo = new Lead(null, correo, dni,celular, asesorId ,canalAtencion, true, false);
        return repo.guardarLead(nuevo);
    }
}
