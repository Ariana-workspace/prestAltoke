package com.ari.pestaltoke.infraestructure.adapter.in.rest.Asesor;

import com.ari.pestaltoke.application.port.in.lead.PinUseCase;
import com.ari.pestaltoke.application.port.in.lead.RegistrarLeadUseCase;
import com.ari.pestaltoke.application.port.in.lead.ValidarPinUseCase;
import com.ari.pestaltoke.domain.model.lead.Lead;
import com.ari.pestaltoke.infraestructure.adapter.in.rest.dto.lead.CrearLeadReq;
import com.ari.pestaltoke.infraestructure.adapter.in.rest.dto.lead.EnviarPinReq;
import com.ari.pestaltoke.infraestructure.adapter.in.rest.dto.lead.ValidarPinReq;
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
    private final PinUseCase pinUseCase;
    private final ValidarPinUseCase validarPinUseCase;

    public LeadController(RegistrarLeadUseCase registrarLeadUseCase, PinUseCase pinUseCase, ValidarPinUseCase validarPinUseCase) {
        this.registrarLeadUseCase = registrarLeadUseCase;
        this.pinUseCase = pinUseCase;
        this.validarPinUseCase = validarPinUseCase;
    }

    @PostMapping("/registerLead")
    public ResponseEntity<Map<String, Object>> registrar(@RequestBody CrearLeadReq req){
        System.out.println("correo:"+ req.correo());
        System.out.println("dni:"+ req.dni());
        System.out.println("celular:"+ req.celular());
        System.out.println("asesorId:"+ req.asesorId());
        System.out.println("canal:"+ req.canalAtencion());
        System.out.println("consentimientoDatos:"+ req.consentimientoDatos());
        System.out.println("consentimientoComercial:"+ req.consentimientoComercial());

        Lead l = registrarLeadUseCase.crearLead(
                req.correo(),
                req.dni(),
                req.celular(),
                req.asesorId(),
                req.canalAtencion()

        );
        return ResponseEntity.status(201).body(Map.of("id", l.getId()));
    }

    @PostMapping("/pin/enviar")
    public ResponseEntity<Map<String, String>> enviarPin(@RequestBody EnviarPinReq req) {
        pinUseCase.enviarPin(req.celular());
        return ResponseEntity.ok(Map.of("mensaje", "PIN enviado"));
    }

    @PostMapping("/pin/validar")
    public ResponseEntity<Map<String, String>> validarPin(@RequestBody ValidarPinReq req) {
        System.out.println("[" + req.celular() + "] [" + req.pin() + "]");
        validarPinUseCase.validarPin(req.celular(), req.pin());
        return ResponseEntity.ok(Map.of("mensaje", "PIN validado"));
    }
}
