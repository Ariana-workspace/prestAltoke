package com.ari.pestaltoke.application.service.lead;

import com.ari.pestaltoke.application.port.in.lead.PinUseCase;
import com.ari.pestaltoke.application.port.out.lead.SmsPort;

import java.security.SecureRandom;

public class EnviarPinService implements PinUseCase {
    private final SmsPort smsPort;

    public EnviarPinService(SmsPort smsPort) {
        this.smsPort = smsPort;
    }

    @Override
    public void enviarPin(String celular) {
        String pin = String.format("%04d", new SecureRandom().nextInt(10000));
        smsPort.enviarPin(celular, pin);
    }
}
