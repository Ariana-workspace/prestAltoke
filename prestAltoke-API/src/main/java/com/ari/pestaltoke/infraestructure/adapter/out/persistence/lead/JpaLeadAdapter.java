package com.ari.pestaltoke.infraestructure.adapter.out.persistence.lead;

import com.ari.pestaltoke.application.port.out.lead.LeadRepositoryPort;
import com.ari.pestaltoke.domain.model.lead.Lead;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class JpaLeadAdapter implements LeadRepositoryPort {
    private final LeadJpaRepository leadRepo;

    public JpaLeadAdapter(LeadJpaRepository leadRepo) {
        this.leadRepo = leadRepo;
    }

    @Override
    public Optional<Lead> buscarPorCorreo(String correo) {
        return leadRepo.findByCorreo(correo).map(this::aDominio);
    }

    @Override
    public Lead guardarLead(Lead lead) {
        LeadEntity l = new LeadEntity();
        l.setId(lead.getId());
        l.setCorreo(lead.getCorreo());
        l.setDni(lead.getDni());
        l.setCelular(lead.getCelular());
        l.setCanalAtencion(lead.getCanalAtencion());
        l.setAsesorId(lead.getAsesorId());
        l.setConsentimientoComercial(lead.isConsentimientoComercial());
        l.setConsentimientoDatos(lead.isConsentimientoDatos());
        return aDominio(leadRepo.save(l));
    }

    @Override
    public Lead editarConsentimientos(Long id, boolean consentimientoDatos, boolean consentimientoComercial) {
        LeadEntity l = leadRepo.findById(id).orElseThrow(() -> new RuntimeException("No existe tal id"));
        l.setConsentimientoDatos(consentimientoDatos);
        l.setConsentimientoComercial(consentimientoComercial);
        return aDominio(leadRepo.save(l));
    }

    @Override
    public boolean existePorCorreo(String correo) {
        return leadRepo.existsByCorreo(correo);
    }

    private Lead aDominio(LeadEntity lead){
        return new Lead(
                lead.getId(),
                lead.getCorreo(),
                lead.getDni(),
                lead.getCelular(),
                lead.getCanalAtencion(),
                lead.getAsesorId()
        );
    }
}
