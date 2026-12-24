package com.ari.pestaltoke.infraestructure.adapter.out.persistence.pinOut;

import com.ari.pestaltoke.application.port.out.lead.PinOtpRepositoryPort;
import com.ari.pestaltoke.domain.model.lead.PinOtp;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class PinOtpAdapter implements PinOtpRepositoryPort {

    private final PinOtpJpaRepository jpa;

    public PinOtpAdapter(PinOtpJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public PinOtp guardar(PinOtp pin) {
        PinOtpEntity e = new PinOtpEntity();
                e.setId(pin.getId());
                e.setCelular(pin.getCelular());
                e.setPinHasheado(pin.getPinHasheado());
                e.setVencimiento(pin.getVencimiento());
                e.setIntentos(pin.getIntentos());
                e.setValidado(pin.isValidado());
                return aDominio(jpa.save(e));
    }

    @Override
    public Optional<PinOtp> buscarUltimoPorCelular(String celular) {
        return jpa.findFirstByCelularOrderByIdDesc(celular).map(this::aDominio);
    }

    private PinOtp aDominio(PinOtpEntity e) {
        return new PinOtp(
                e.getId(),
                e.getCelular(),
                e.getPinHasheado(),
                e.getVencimiento(),
                e.getIntentos(),
                e.isValidado()
        );
    }
}
