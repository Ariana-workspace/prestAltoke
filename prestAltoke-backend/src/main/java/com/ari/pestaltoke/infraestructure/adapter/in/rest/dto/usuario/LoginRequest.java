package com.ari.pestaltoke.infraestructure.adapter.in.rest.dto.usuario;

public record LoginRequest(
        String email,
        String password
) {}