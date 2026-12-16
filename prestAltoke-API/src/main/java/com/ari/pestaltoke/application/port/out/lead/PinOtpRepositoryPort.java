package com.ari.pestaltoke.application.port.out.lead;

import com.ari.pestaltoke.domain.model.lead.PinOtp;

import java.util.Optional;

public interface PinOtpRepositoryPort {
    PinOtp guardar(PinOtp pin);
    Optional<PinOtp> buscarUltimoPorCelular(String celular);
}
