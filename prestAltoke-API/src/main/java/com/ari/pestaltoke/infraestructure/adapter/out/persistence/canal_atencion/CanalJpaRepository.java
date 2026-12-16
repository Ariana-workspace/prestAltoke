package com.ari.pestaltoke.infraestructure.adapter.out.persistence.canal_atencion;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CanalJpaRepository extends JpaRepository<CanalAtencionEntity, Long> {
    @Query("""
    SELECT c FROM CanalEntity c
    WHERE c.id IN (SELECT ac.canalId FROM AsesorCanalEntity ac
                   WHERE ac.codigoAsesor = :codigo)
    ORDER BY c.descripcion ASC
    """)
    List<CanalAtencionEntity> listarPorAsesor(@Param("codigo") String codigo);
}
