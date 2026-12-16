package com.ari.pestaltoke.application.port.out.lead;

public interface SmsPort {
    void enviarPin(String celular, String mensaje);
}
