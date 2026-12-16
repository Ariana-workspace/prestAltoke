package com.ari.pestaltoke.infraestructure.adapter.out.persistence.pinOut;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "pinOut")
public class PinOtpEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String celular;
    @Column(nullable = false)
    private String pinHasheado;
    @Column(nullable = false)
    private LocalDateTime vencimiento;
    @Column(nullable = false)
    private int intentos;
    @Column(nullable = false)
    private boolean validado;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getPinHasheado() {
        return pinHasheado;
    }

    public void setPinHasheado(String pinHasheado) {
        this.pinHasheado = pinHasheado;
    }

    public LocalDateTime getVencimiento() {
        return vencimiento;
    }

    public void setVencimiento(LocalDateTime vencimiento) {
        this.vencimiento = vencimiento;
    }

    public int getIntentos() {
        return intentos;
    }

    public void setIntentos(int intentos) {
        this.intentos = intentos;
    }

    public boolean isValidado() {
        return validado;
    }

    public void setValidado(boolean validado) {
        this.validado = validado;
    }
}
