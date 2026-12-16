package com.ari.pestaltoke.application.port.in.lead;

import com.ari.pestaltoke.domain.model.lead.Lead;

public interface RegistrarLeadUseCase {
    Lead crearLead(
            String correo,
            String dni,
            String celular,
            Long asesorId,
            Long canalAtencion
    );
}
