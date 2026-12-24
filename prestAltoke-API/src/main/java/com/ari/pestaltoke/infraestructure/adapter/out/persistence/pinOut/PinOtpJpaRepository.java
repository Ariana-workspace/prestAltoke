package com.ari.pestaltoke.infraestructure.adapter.out.persistence.pinOut;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PinOtpJpaRepository extends JpaRepository<PinOtpEntity, Long> {
    Optional<PinOtpEntity> findFirstByCelularOrderByIdDesc(String celular);

}
