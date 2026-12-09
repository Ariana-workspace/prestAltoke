package com.ari.pestaltoke.infraestructure.adapter.in.rest.dto.lead;

public record CrearLeadReq(
        String correo,
        String dni,
        String celular,
        String asesorId,
        Long canalAtencion,
        boolean consentimientoDatos,
        boolean consentimientoComercial
) {
}
