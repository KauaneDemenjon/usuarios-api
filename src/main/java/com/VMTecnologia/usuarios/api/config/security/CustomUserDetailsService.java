package com.VMTecnologia.usuarios.api.config.security;

import com.VMTecnologia.usuarios.api.model.Usuario;
import com.VMTecnologia.usuarios.api.repository.UsuarioRepository;
import com.VMTecnologia.usuarios.api.utils.ResponseMessages;
import com.VMTecnologia.usuarios.api.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private  final UsuarioRepository usuarioRepository;

    @Autowired
    CustomUserDetailsService (UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String userEmail) throws UsernameNotFoundException {
        Usuario usuario = this.usuarioRepository.findByEmail(userEmail);
        if (!StringUtils.isNulo(usuario)) throw new UsernameNotFoundException(ResponseMessages.USUARIO_NAO_ENCONTRADO);
        return new org.springframework.security.core.userdetails.User(usuario.getEmail(), usuario.getSenha(), new ArrayList<>());
    }
}