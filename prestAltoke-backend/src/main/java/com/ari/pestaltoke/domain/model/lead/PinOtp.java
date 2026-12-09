package com.ari.pestaltoke.domain.model.lead;

import lombok.Data;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class PinOtp {
    private final Long id;
    private final String celular;
    private final String pinHasheado;
    private final LocalDateTime vencimiento;
    private int intentos;
    private boolean validado;

    public PinOtp(Long id, String celular, String pinHasheado, LocalDateTime vencimiento, Integer intentos, boolean validado) {
        this.id = id;
        this.celular = celular;
        this.pinHasheado = pinHasheado;
        this.vencimiento = vencimiento;
        this.intentos = intentos;
        this.validado = validado;
    }

    public Long getId() {
        return id;
    }

    public String getCelular() {
        return celular;
    }

    public String getPinHasheado() {
        return pinHasheado;
    }

    public LocalDateTime getVencimiento() {
        return vencimiento;
    }

    public boolean isValidado() {
        return validado;
    }

    public int getIntentos() {
        return intentos;
    }

    public void registrarIntento(){
        intentos+=1;
    }
    public void marcarValidado(){
       this.validado = true;
    }
    public boolean estaVencido(){
        return LocalDateTime.now().isAfter(getVencimiento());
    }
}
