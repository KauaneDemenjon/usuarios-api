package com.VMTecnologia.usuarios.api.controller;

import com.VMTecnologia.usuarios.api.model.dto.request.LoginRequestDto;
import com.VMTecnologia.usuarios.api.model.dto.ResponseDTO;
import com.VMTecnologia.usuarios.api.model.dto.response.ApiResponse;
import com.VMTecnologia.usuarios.api.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")

public class LoginController {
    private final UsuarioService usuarioService;

    @Autowired
    public LoginController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping()
    public ResponseEntity<ApiResponse<ResponseDTO>> login(@RequestBody LoginRequestDto body) {
        return  usuarioService.login(body);

    }
}
