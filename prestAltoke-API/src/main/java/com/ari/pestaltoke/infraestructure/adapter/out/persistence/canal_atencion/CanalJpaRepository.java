package com.ari.pestaltoke.infraestructure.adapter.out.persistence.canal_atencion;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CanalJpaRepository extends JpaRepository<CanalAtencionEntity, Long> {
    @Query("""
    SELECT c FROM CanalAtencionEntity c
    WHERE c.id IN (SELECT ac.canal_id FROM AsesorCanalEntity ac
                   WHERE ac.codigoAsesor = :codigo)
    ORDER BY c.descripcion ASC
    """)
    List<CanalAtencionEntity> listarPorAsesor(@Param("codigo") Long codigo);
}
