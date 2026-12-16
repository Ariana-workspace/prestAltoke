package com.ari.pestaltoke.application.port.in.usuario;

import com.ari.pestaltoke.domain.model.user.User;

public interface ResetPasswordUseCase {
    User resetear(String token, String password);
}
