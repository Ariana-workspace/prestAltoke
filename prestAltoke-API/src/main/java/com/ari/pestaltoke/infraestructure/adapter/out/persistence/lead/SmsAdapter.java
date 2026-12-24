package com.ari.pestaltoke.infraestructure.adapter.out.persistence.lead;

import com.ari.pestaltoke.application.port.out.lead.SmsPort;
import org.springframework.stereotype.Component;

@Component
public class SmsAdapter implements SmsPort {
    @Override
    public void enviarPin(String celular, String mensaje) {
        System.out.println(celular + "enviando PIN:" + mensaje);
    }
}
