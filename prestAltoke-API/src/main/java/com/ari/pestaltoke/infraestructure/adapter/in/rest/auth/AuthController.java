package com.ari.pestaltoke.infraestructure.adapter.in.rest.auth;

import com.ari.pestaltoke.application.port.in.usuario.ForgotPasswordUseCase;
import com.ari.pestaltoke.application.port.in.usuario.LoginUseCase;
import com.ari.pestaltoke.application.port.in.usuario.RegistrarUsuarioUseCase;
import com.ari.pestaltoke.application.port.in.usuario.ResetPasswordUseCase;
import com.ari.pestaltoke.domain.model.user.User;
import com.ari.pestaltoke.infraestructure.adapter.in.rest.dto.usuario.ForgotPassReq;
import com.ari.pestaltoke.infraestructure.adapter.in.rest.dto.usuario.ResetPasswordReq;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final LoginUseCase loginUseCase;
    private final ForgotPasswordUseCase forgotPasswordUseCase;
    private final RegistrarUsuarioUseCase registrarUseCase;
    private final ResetPasswordUseCase resetPasswordUseCase;

    public AuthController(LoginUseCase loginUseCase, ForgotPasswordUseCase forgotPasswordUseCase, RegistrarUsuarioUseCase registrarUseCase, ResetPasswordUseCase resetPasswordUseCase) {
        this.loginUseCase = loginUseCase;
        this.forgotPasswordUseCase = forgotPasswordUseCase;
        this.registrarUseCase = registrarUseCase;
        this.resetPasswordUseCase = resetPasswordUseCase;
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody AuthRequest req) {
        String token = loginUseCase.login(req.email(), req.password());
        return ResponseEntity.ok(Map.of("token", token));
    }
    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@RequestBody AuthController.AuthRequest req) {
        System.out.println("Email: " + req.email());
        System.out.println("Password: " + req.password());
        System.out.println("Nombre: " + req.nombre());
        System.out.println("Username: " + req.username());
        System.out.println("Rol: " + req.rol());
        User u = registrarUseCase.registrar(
                req.email(),
                req.password(),
                req.nombre(),
                req.username(),
                req.rol());

        return ResponseEntity.status(201).body(Map.of("id", u.getId(), "email", u.getEmail()));
    }
    public record AuthRequest(String email, String password, String nombre, String username, Long rol) {}

    @PostMapping("/forgot-password")
    public ResponseEntity<Map<String, String>> olvidar(@RequestBody ForgotPassReq req){
        String response = forgotPasswordUseCase.olvidar(req.email());
        return ResponseEntity.ok(Map.of("response", response));
    }
    @PostMapping("/reset-password")
    public ResponseEntity<Map<String, String>> reiniciar(@RequestBody ResetPasswordReq req){
        resetPasswordUseCase.resetear(req.token(), req.password());
        return ResponseEntity.ok(Map.of("mensaje", "Contraseña actualizada"));
    }

}