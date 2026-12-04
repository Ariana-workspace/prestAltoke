package com.ari.pestaltoke.infraestructure.adapter.out.persistence.lead;

import com.ari.pestaltoke.application.port.out.lead.LeadRepositoryPort;
import com.ari.pestaltoke.domain.model.lead.Lead;

import java.util.Optional;

public class JpaLeadAdapter implements LeadRepositoryPort {
    @Override
    public Optional<Lead> buscarPorCorreo(String correo) {
        return Optional.empty();
    }

    @Override
    public Lead guardarLead(Lead lead) {
        return null;
    }

    @Override
    public Lead editarConsentimientos(Long id, boolean consentimientoDatos, boolean consentimientoComercial) {
        return null;
    }
}
