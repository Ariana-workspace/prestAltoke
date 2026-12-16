package com.ari.pestaltoke.application.service.lead;

import com.ari.pestaltoke.application.port.in.lead.ValidarPinUseCase;
import com.ari.pestaltoke.application.port.out.lead.PinOtpRepositoryPort;
import com.ari.pestaltoke.application.port.out.usuario.PasswordPort;
import com.ari.pestaltoke.domain.model.lead.PinOtp;
import org.springframework.stereotype.Service;

@Service
public class ValidarPinService implements ValidarPinUseCase {
    private final PinOtpRepositoryPort pinOtpRepositoryPort;
    private final PasswordPort passwordPort;

    public ValidarPinService(PinOtpRepositoryPort pinOtpRepositoryPort, PasswordPort passwordPort) {
        this.pinOtpRepositoryPort = pinOtpRepositoryPort;
        this.passwordPort = passwordPort;
    }

    public void validarPin(String celular, String pin){
        PinOtp p =pinOtpRepositoryPort.buscarUltimoPorCelular(celular)
                .orElseThrow(() -> new RuntimeException("No existe el número de celular"));
        if(p.estaVencido()){
            throw new RuntimeException("Pin vencido, volver a intentar");
        }else if(p.getIntentos() >= 3){
            throw new RuntimeException("Ya se hicieron 3 intentos");
        }else if(passwordPort.coincide(pin, p.getPinHasheado())){
            p.setValidado(true);
            pinOtpRepositoryPort.guardar(p);
        }else{
            p.registrarIntento();
            pinOtpRepositoryPort.guardar(p);
            throw new RuntimeException("Pin incorrecto🐤🔪");
        }
    }

}
