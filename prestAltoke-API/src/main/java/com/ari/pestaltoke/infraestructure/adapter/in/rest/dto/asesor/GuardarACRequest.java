package com.ari.pestaltoke.infraestructure.adapter.in.rest.dto.asesor;

import com.ari.pestaltoke.domain.model.canal_atencion.Asesor_canal;

public record GuardarACRequest(Long asesorId, Long canalId) {}