package com.ari.pestaltoke.application.service.lead;

import com.ari.pestaltoke.application.port.in.lead.PinUseCase;
import com.ari.pestaltoke.application.port.out.lead.PinOtpRepositoryPort;
import com.ari.pestaltoke.application.port.out.lead.SmsPort;
import com.ari.pestaltoke.application.port.out.usuario.PasswordPort;
import com.ari.pestaltoke.domain.model.lead.PinOtp;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
public class EnviarPinService implements PinUseCase {
    private final SmsPort smsPort;
    private final PasswordPort passwordPort;
    private final PinOtpRepositoryPort pinPort;

    public EnviarPinService(SmsPort smsPort, PasswordPort passwordPort, PinOtpRepositoryPort pinPort) {
        this.smsPort = smsPort;
        this.passwordPort = passwordPort;

        this.pinPort = pinPort;
    }

    @Override
    public void enviarPin(String celular) {
        String pin = String.format("%04d", new SecureRandom().nextInt(10000));
        String hash = passwordPort.hashear(pin);
        PinOtp nuevo = new PinOtp(
                null,
                celular,
                hash,
                LocalDateTime.now().plusMinutes(5),
                0,
                false
        );
        pinPort.guardar(nuevo);
        smsPort.enviarPin(celular, "Tu código prestAltoke es: " + pin);
    }
}
