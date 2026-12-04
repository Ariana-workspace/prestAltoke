package com.ari.pestaltoke.infraestructure.adapter.in.rest.dto.lead;

import com.ari.pestaltoke.domain.model.canal_atencion.Canal_atencion;

public record CrearLeadReq(
        String correo,
        String dni,
        String celular,
        String asesorId,
        Canal_atencion canalAtencion,
        boolean consentimientoDatos,
        boolean consentimientoComercial
) {
}
