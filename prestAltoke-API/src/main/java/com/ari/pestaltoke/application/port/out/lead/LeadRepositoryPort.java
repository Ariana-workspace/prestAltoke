package com.ari.pestaltoke.application.port.out.lead;

import com.ari.pestaltoke.domain.model.lead.Lead;

import java.util.Optional;

public interface LeadRepositoryPort {
    Optional<Lead> buscarPorCorreo(String correo);
    Lead guardarLead(Lead lead);
    Lead editarConsentimientos(Long id,boolean consentimientoDatos, boolean consentimientoComercial);
    boolean existePorCorreo(String correo);

}
