package com.VMTecnologia.usuarios.api.mapper;

import com.VMTecnologia.usuarios.api.model.Usuario;
import com.VMTecnologia.usuarios.api.model.dto.UsuarioDTO;
import com.VMTecnologia.usuarios.api.utils.StringUtils;

public class UsuarioMapper {

    public static UsuarioDTO toDTO(Usuario usuario) {
        if (usuario == null) return null;

        return new UsuarioDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail()
        );
    }

    public static Usuario toEntity(UsuarioDTO dto) {
        if (dto == null) return null;

        Usuario usuario = new Usuario();
        usuario.setId(dto.id());
        usuario.setNome(dto.nome());
        usuario.setEmail(dto.email());

        return usuario;
    }

    public static Usuario atualizarEntidade(Usuario usuario, Usuario usuarioEditado) {
        if (!StringUtils.isNullOrBlank(usuarioEditado.getNome())) {
            usuario.setNome(usuarioEditado.getNome());
        }
        if (!StringUtils.isNullOrBlank(usuarioEditado.getEmail())) {
            usuario.setEmail(usuarioEditado.getEmail());
        }
        if (!StringUtils.isNullOrBlank(usuarioEditado.getSenha())) {
            usuario.setSenha(usuarioEditado.getSenha());
        }
        return usuario;
    }
}
