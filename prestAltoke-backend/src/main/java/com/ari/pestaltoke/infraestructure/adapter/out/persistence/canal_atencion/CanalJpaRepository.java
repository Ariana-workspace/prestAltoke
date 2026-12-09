package com.ari.pestaltoke.infraestructure.adapter.out.persistence.canal_atencion;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CanalJpaRepository extends JpaRepository<CanalAtencionEntity, String> {
}
