package com.VMTecnologia.usuarios.api.controller;

import com.VMTecnologia.usuarios.api.model.Usuario;
import com.VMTecnologia.usuarios.api.model.dto.UsuarioDTO;
import com.VMTecnologia.usuarios.api.model.dto.response.ApiResponse;
import com.VMTecnologia.usuarios.api.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/usuario")

public class UsuarioController {

    private final UsuarioService usuarioService;

    @Autowired
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/cadastrar")
    public ResponseEntity<ApiResponse<UsuarioDTO>> criarUsuario (@RequestBody Usuario usuario) {
        return usuarioService.cadastrarUsuario(usuario);
    }

    @PutMapping("/editar/{idUsuario}")
    public ResponseEntity<ApiResponse<UsuarioDTO>> editUsuario(
            @PathVariable Long idUsuario,
            @RequestBody Usuario usuario) {
        return usuarioService.editarUsuario(idUsuario, usuario);

    }

    @PostMapping("/filtrar")
    public Page<UsuarioDTO> filtrarUsuarios(@RequestBody UsuarioDTO filtro, Pageable pageable) {
        return usuarioService.filtrarUsuarios(filtro, pageable);
    }

    @PostMapping("/{idUsuario}")
    public UsuarioDTO buscaUsuario(@PathVariable Long idUsuario) {
        return usuarioService.buscaUsuario(idUsuario);
    }
}
