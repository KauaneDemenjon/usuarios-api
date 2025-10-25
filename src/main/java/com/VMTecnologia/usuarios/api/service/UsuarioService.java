package com.VMTecnologia.usuarios.api.service;

import com.VMTecnologia.usuarios.api.config.interceptor.TenantContext;
import com.VMTecnologia.usuarios.api.mapper.UsuarioMapper;
import com.VMTecnologia.usuarios.api.model.Email;
import com.VMTecnologia.usuarios.api.model.Usuario;
import com.VMTecnologia.usuarios.api.model.dto.request.LoginRequestDto;
import com.VMTecnologia.usuarios.api.model.dto.ResponseDTO;
import com.VMTecnologia.usuarios.api.model.dto.UsuarioDTO;
import com.VMTecnologia.usuarios.api.model.dto.response.ApiResponse;
import com.VMTecnologia.usuarios.api.utils.ApiResponseFactory;
import com.VMTecnologia.usuarios.api.utils.ResponseMessages;
import com.VMTecnologia.usuarios.api.config.security.TokenService;
import com.VMTecnologia.usuarios.api.repository.UsuarioRepository;
import com.VMTecnologia.usuarios.api.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final TokenService tokenService;
    private final EmailService emailService;
    private final ApiResponseFactory apiResponseFactory;

    @Autowired
    public UsuarioService(UsuarioRepository repository, TokenService tokenService, EmailService emailService, ApiResponseFactory apiResponseFactory) {
        this.repository = repository;
        this.tokenService = tokenService;
        this.emailService = emailService;
        this.apiResponseFactory = apiResponseFactory;
    }

    public ResponseEntity<ApiResponse<UsuarioDTO>> cadastrarUsuario(Usuario usuarioCadastrar) {
        String tenant = TenantContext.getTenant();
        if(!usuarioCadastrar.isValido())
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).
                body(apiResponseFactory.getError(usuarioCadastrar.getMensagemValidacao()));

        boolean usuarioJaExistente = this.existsByEmail(usuarioCadastrar.getEmail());
        if (usuarioJaExistente)
            return ResponseEntity.status(HttpStatus.CONFLICT).
                body(apiResponseFactory.getError(ResponseMessages.EMAIL_EM_USO));

        usuarioCadastrar.setSenha(StringUtils.codificaSenha(usuarioCadastrar.getSenha()));
        Usuario usuarioSalvo = repository.save(usuarioCadastrar);

        UsuarioDTO dto = UsuarioMapper.toDTO(usuarioSalvo);

        boolean emailEnviado = emailService.enviarEmail(new Email
                    (usuarioCadastrar.getEmail(), ResponseMessages.ASSUNTO_CADASTRO, ResponseMessages.MSG_USUARIO_CADASTRADO));

        if(emailEnviado) System.out.println(ResponseMessages.EMAIL_ENVIADO_SUCESSO);
        else System.out.println(ResponseMessages.EMAIL_NAO_ENVIADO);

        return ResponseEntity.ok(apiResponseFactory.getSuccess(dto, ResponseMessages.USUARIO_CADASTRADO_SUCESSO));
    }

    public ResponseEntity<ApiResponse<UsuarioDTO>> editarUsuario(Long idUsuario, Usuario usuarioEditar) {
        Usuario usuario = repository.findById(idUsuario);
        if (!StringUtils.isNulo(usuario))
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).
                    body(apiResponseFactory.getError(ResponseMessages.USUARIO_NAO_ENCONTRADO));

        Usuario usuarioSalvar = UsuarioMapper.atualizarEntidade(usuario, usuarioEditar);


        if(!usuarioSalvar.isValido())
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).
                body(apiResponseFactory.getError(usuarioSalvar.getMensagemValidacao()));

        usuarioSalvar.setSenha(StringUtils.codificaSenha(usuarioSalvar.getSenha()));

        repository.save(usuarioSalvar);

        UsuarioDTO dto = UsuarioMapper.toDTO(usuarioSalvar);

        boolean emailEnviado = emailService.enviarEmail(new Email
                    (usuario.getEmail(), ResponseMessages.ASSUNTO_EDICAO, ResponseMessages.MSG_USUARIO_EDITADO));

        if(emailEnviado) System.out.println(ResponseMessages.EMAIL_ENVIADO_SUCESSO);
        else System.out.println(ResponseMessages.EMAIL_NAO_ENVIADO);

        return ResponseEntity.ok(apiResponseFactory.getSuccess(dto, ResponseMessages.USUARIO_CADASTRADO_SUCESSO));
    }


    public ResponseEntity<ApiResponse<ResponseDTO>> login(LoginRequestDto body) {
        Usuario usuario = repository.findByEmail(body.email());
        if(!StringUtils.isNulo(usuario))
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).
                    body(apiResponseFactory.getError(ResponseMessages.USUARIO_NAO_ENCONTRADO));

        if (!StringUtils.isSenhaCorreta(usuario.getSenha(), body.senha())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).
                    body(apiResponseFactory.getError(ResponseMessages.TOKEN_ERRO));
        }

        String token = tokenService.generateToken(usuario);
        ResponseDTO dto = new ResponseDTO(usuario.getNome(), token);
        return ResponseEntity.ok(apiResponseFactory.getSuccess(dto, ResponseMessages.TOKEN_SUCESSO));
    }

    public Page<UsuarioDTO> filtrarUsuarios(UsuarioDTO filtro, Pageable pageable) {
        String nome = (filtro.nome() == null || filtro.nome().isBlank()) ? null : filtro.nome();
        String email = (filtro.email() == null || filtro.email().isBlank()) ? null : filtro.email();

        return repository.filtrarUsuarios(nome, email, pageable);
    }

    public UsuarioDTO buscaUsuario(Long idUsuario) {
        Usuario Usuario  = repository.findById(idUsuario);
        return UsuarioMapper.toDTO(Usuario);
    }

    private boolean existsByEmail(String email){
        return repository.existsByEmail(email);
    }


}
