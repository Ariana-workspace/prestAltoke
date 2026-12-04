package com.ari.pestaltoke.application.port.in.lead;

import com.ari.pestaltoke.domain.model.canal_atencion.Canal_atencion;
import com.ari.pestaltoke.domain.model.codigo_asesor.Asesor;
import com.ari.pestaltoke.domain.model.lead.Lead;

public interface RegistrarLeadUseCase {
    Lead crearLead(
            String correo,
            String dni,
            String celular,
            Long asesorId,
            Canal_atencion canalAtencion
    );
}
