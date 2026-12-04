package com.ari.pestaltoke.infraestructure.adapter.out.persistence.lead;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LeadJpaRepository extends JpaRepository<LeadEntity, Long> {
    Optional<LeadEntity> findByCorreo(String correo);
    boolean existsByCorreo(String correo);
}
