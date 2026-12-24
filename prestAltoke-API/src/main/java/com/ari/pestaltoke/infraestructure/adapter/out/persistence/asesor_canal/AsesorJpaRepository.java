package com.ari.pestaltoke.infraestructure.adapter.out.persistence.asesor_canal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AsesorJpaRepository extends JpaRepository<AsesorCanalEntity,Long > {

}
