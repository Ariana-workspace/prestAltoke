package com.ari.pestaltoke.infraestructure.adapter.in.rest.Asesor;

import com.ari.pestaltoke.application.port.in.lead.RegistrarLeadUseCase;
import com.ari.pestaltoke.infraestructure.adapter.in.rest.dto.lead.CrearLeadReq;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth/asesor")
public class LeadController {
    private final RegistrarLeadUseCase registrarLeadUseCase;

    public LeadController(RegistrarLeadUseCase registrarLeadUseCase) {
        this.registrarLeadUseCase = registrarLeadUseCase;
    }

    @PostMapping()
    public ResponseEntity<Map<String, Object>> registrar(@RequestBody CrearLeadReq req){
        System.out.println("correo:"+ req.correo());
        System.out.println("correo:"+ req.correo());
        System.out.println("correo:"+ req.correo());
        System.out.println("correo:"+ req.correo());
        System.out.println("correo:"+ req.correo());

    }
}
