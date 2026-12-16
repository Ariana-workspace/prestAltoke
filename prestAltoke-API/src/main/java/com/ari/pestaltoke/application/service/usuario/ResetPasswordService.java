package com.ari.pestaltoke.application.service.usuario;

import com.ari.pestaltoke.application.port.in.usuario.ResetPasswordUseCase;
import com.ari.pestaltoke.application.port.out.usuario.PasswordPort;
import com.ari.pestaltoke.application.port.out.usuario.TokenPort;
import com.ari.pestaltoke.application.port.out.usuario.UsuarioRepositoryPort;
import com.ari.pestaltoke.domain.model.user.User;
import org.springframework.stereotype.Service;

@Service
public class ResetPasswordService implements ResetPasswordUseCase {
    private final TokenPort tokenPort;
    private final UsuarioRepositoryPort usuarioRepositoryPort;
    private final PasswordPort passwordPort;

    public ResetPasswordService(TokenPort tokenPort, UsuarioRepositoryPort usuarioRepositoryPort, PasswordPort passwordPort) {
        this.tokenPort = tokenPort;
        this.usuarioRepositoryPort = usuarioRepositoryPort;
        this.passwordPort = passwordPort;
    }

    public User resetear(String token, String password) {
        String email = tokenPort.extraerEmailReset(token);
        String passNew=passwordPort.hashear(password);
        User usuario = usuarioRepositoryPort.buscarPorEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        User guardarContraseña = new User(
                usuario.getId(),
                email,
                passNew,
                usuario.getEstado(),
                usuario.getNombre(),
                usuario.getUsername(),
                usuario.getRol()
        );
        usuarioRepositoryPort.guardar(guardarContraseña);

        return guardarContraseña;
    }
}
