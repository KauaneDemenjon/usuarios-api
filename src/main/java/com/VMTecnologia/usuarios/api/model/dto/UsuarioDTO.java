package com.VMTecnologia.usuarios.api.model.dto;

public record UsuarioDTO(
        Long id,
        String nome,
        String email
) { }