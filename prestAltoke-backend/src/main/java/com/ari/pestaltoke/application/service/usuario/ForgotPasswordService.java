package com.ari.pestaltoke.application.service.usuario;

import com.ari.pestaltoke.application.port.in.usuario.ForgotPasswordUseCase;
import com.ari.pestaltoke.application.port.out.usuario.EmailPort;
import com.ari.pestaltoke.application.port.out.usuario.TokenPort;
import com.ari.pestaltoke.application.port.out.usuario.UsuarioRepositoryPort;
import com.ari.pestaltoke.domain.exception.EmailYaRegistradoException;
import com.ari.pestaltoke.domain.model.user.User;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ForgotPasswordService implements ForgotPasswordUseCase {
    private final TokenPort tokens;
    private final UsuarioRepositoryPort repo;
    private final EmailPort emailPort;

    public ForgotPasswordService(TokenPort tokens, UsuarioRepositoryPort repo, EmailPort emailPort) {
        this.tokens = tokens;
        this.emailPort= emailPort;
        this.repo = repo;
    }


    @Override
    public String olvidar(String email) {
        Optional<User> e = repo.buscarPorEmail(email);
        String urlBase = "http://localhost:2026/api/auth";
        e.ifPresent(user ->
                {
                    String token = tokens.generarReset(user);
                    String link = urlBase + "/reset-password?token="+token;
                    emailPort.enviarCorreo(user.getEmail(), link);
                }
        );
        return "uwu";
    }
}
