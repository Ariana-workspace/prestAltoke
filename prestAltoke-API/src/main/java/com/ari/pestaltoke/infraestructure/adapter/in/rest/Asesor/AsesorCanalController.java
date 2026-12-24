package com.ari.pestaltoke.infraestructure.adapter.in.rest.Asesor;


import com.ari.pestaltoke.application.port.in.asesor_canal.GuardarAsesorCanalUseCase;
import com.ari.pestaltoke.domain.model.canal_atencion.Asesor_canal;
import com.ari.pestaltoke.infraestructure.adapter.in.rest.dto.asesor.GuardarACRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth/asesor")
public class AsesorCanalController {
    private final GuardarAsesorCanalUseCase guardarAsesorCanalUseCase;


    public AsesorCanalController(GuardarAsesorCanalUseCase guardarAsesorCanalUseCase) {
        this.guardarAsesorCanalUseCase = guardarAsesorCanalUseCase;
    }

    @PostMapping("/asesor_canal")
    public ResponseEntity<Map<String, Object>> guardarAsesorCanal(@RequestBody GuardarACRequest req) {
        System.out.println(req.asesorId() + " / " + req.canalId());
        Asesor_canal guardado = guardarAsesorCanalUseCase.guardar(
                new Asesor_canal(null, req.asesorId(), req.canalId())
        );
        return ResponseEntity.ok(Map.of(
                "mensaje", "Canal asignado al asesor",
                "id", guardado.getId()
        ));
    }
}
