package com.ari.pestaltoke.domain.model.lead;

import lombok.Data;

@Data
public class Lead {
    private final Long id;
    private final String correo;
    private final String dni;
    private final String celular;
    private Long asesorId;
    private Long canalAtencion;
    private boolean consentimientoDatos;
    private boolean consentimientoComercial;

    public Lead(Long id, String correo, String dni, String celular,
                Long canalAtencion, Long asesorId) {
        this.id = id;
        this.correo = correo;
        this.dni = dni;
        this.celular = celular;
        this.canalAtencion = canalAtencion;
        this.asesorId = asesorId;
    }

    public Lead(Long id, String correo, String dni, String celular, Long asesorId, Long canalAtencion, boolean consentimientoDatos, boolean consentimientoComercial) {
        this.id = id;
        this.correo = correo;
        this.dni = dni;
        this.celular = celular;
        this.asesorId = asesorId;
        this.canalAtencion = canalAtencion;
        this.consentimientoDatos = consentimientoDatos;
        this.consentimientoComercial = consentimientoComercial;
    }

    public boolean isConsentimientoDatos() {
        return consentimientoDatos;
    }

    public boolean isConsentimientoComercial() {
        return consentimientoComercial;
    }

    public Long getId() {
        return id;
    }

    public String getCorreo() {
        return correo;
    }

    public String getDni() {
        return dni;
    }

    public String getCelular() {
        return celular;
    }

    public Long getAsesorId() {
        return asesorId;
    }

    public Long getCanalAtencion() {
        return canalAtencion;
    }
}
