package com.ari.pestaltoke.infraestructure.adapter.in.rest.Asesor;

import com.ari.pestaltoke.application.port.in.canal_atencion.CrearCanalUseCase;
import com.ari.pestaltoke.application.port.in.canal_atencion.ListarCanalUseCase;
import com.ari.pestaltoke.domain.model.canal_atencion.Canal_atencion;
import com.ari.pestaltoke.infraestructure.adapter.in.rest.dto.asesor.CrearCanalRequest;
import com.ari.pestaltoke.infraestructure.adapter.in.rest.dto.asesor.ListCanalAsesorRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth/asesor")
public class CanalController {
    private final ListarCanalUseCase listarCanalUseCase;
    private final CrearCanalUseCase crearCanalUseCase;

    public CanalController(ListarCanalUseCase listarCanalUseCase, CrearCanalUseCase crearCanalUseCase) {
        this.listarCanalUseCase = listarCanalUseCase;
        this.crearCanalUseCase = crearCanalUseCase;
    }

    @GetMapping("/canales/{id}")
    public ResponseEntity<List<Map<String, Object>>> buscarCanalesPorAsesor(@PathVariable Long id) {
        List<Map<String, Object>> canales = listarCanalUseCase.listarPorAsesorCanales(id)
                .stream()
                .map(c -> Map.<String, Object>of(
                        "id", c.getId(),
                        "descripcion", c.getDescripcion()))
                .toList();

        return ResponseEntity.ok(canales);
    }

    @PostMapping("/canal")
    public ResponseEntity<Map<String, Object>> crearCanal(@RequestBody CrearCanalRequest req) {
        Canal_atencion canal = crearCanalUseCase.crearCanal(
                new Canal_atencion(null, req.descripcion())
        );
        return ResponseEntity.ok(Map.of(
                "mensaje", "Canal creado",
                "id", canal.getId()
        ));
    }
}
