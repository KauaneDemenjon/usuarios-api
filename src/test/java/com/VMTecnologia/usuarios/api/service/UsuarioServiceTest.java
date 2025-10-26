package com.VMTecnologia.usuarios.api.service;

import com.VMTecnologia.usuarios.api.config.security.TokenService;
import com.VMTecnologia.usuarios.api.mapper.UsuarioMapper;
import com.VMTecnologia.usuarios.api.model.Email;
import com.VMTecnologia.usuarios.api.model.Usuario;
import com.VMTecnologia.usuarios.api.model.dto.ResponseDTO;
import com.VMTecnologia.usuarios.api.model.dto.UsuarioDTO;
import com.VMTecnologia.usuarios.api.model.dto.request.LoginRequestDto;
import com.VMTecnologia.usuarios.api.model.dto.response.ApiResponse;
import com.VMTecnologia.usuarios.api.repository.UsuarioRepository;
import com.VMTecnologia.usuarios.api.utils.ApiResponseFactory;
import com.VMTecnologia.usuarios.api.utils.StringUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.MockitoAnnotations;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.http.HttpStatus.*;
import org.mockito.InjectMocks;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

class UsuarioServiceTest {

    @Mock
    private UsuarioRepository repository;

    @Mock
    private EmailService emailService;

    @Mock
    private ApiResponseFactory apiResponseFactory;

    @Mock
    private TokenService tokenService;

    @InjectMocks
    private UsuarioService usuarioService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    @DisplayName("Em casos de sucesso usuario deve ser cadastrado no banco")
    void cadastrarUsuarioCasoSucesso() {
        Usuario usuario = new Usuario();
        usuario.setNome("teste");
        usuario.setEmail("teste@teste.com");
        usuario.setSenha("Pass@123");

        when(repository.existsByEmail(anyString())).thenReturn(false);
        when(repository.save(any(Usuario.class))).thenReturn(usuario);
        when(emailService.enviarEmail(any(Email.class))).thenReturn(true);
        when(apiResponseFactory.getSuccess(any(), anyString()))
                .thenReturn(new ApiResponse<>(true, "Usuário salvo com sucesso", usuario));

        ResponseEntity<ApiResponse<UsuarioDTO>> response = usuarioService.cadastrarUsuario(usuario);

        assertEquals(OK, response.getStatusCode());
        verify(repository, times(1)).save(any(Usuario.class));
        verify(emailService, times(1)).enviarEmail(any());
    }

    @Test
    @DisplayName("Deve retornar erro se o usuário for inválido")
    void cadastrarUsuarioCasoErroUsuarioInvalido() {
        Usuario usuario = mock(Usuario.class);
        when(usuario.isValido()).thenReturn(false);
        when(usuario.getMensagemValidacao()).thenReturn("Usuário inválido");

        when(apiResponseFactory.getError(any(), anyString()))
                .thenReturn(new ApiResponse<>(false, "Usuário inavlido", null));

        ResponseEntity<ApiResponse<UsuarioDTO>> response = usuarioService.cadastrarUsuario(usuario);

        assertEquals(BAD_REQUEST, response.getStatusCode());
        verify(repository, never()).save(any());
        verify(apiResponseFactory).getError("Usuário inválido");
    }


    @Test
    @DisplayName("Deve retornar erro se não encontrar usuário")
    void editarUsuario_usuarioNaoEncontrado() {
        Long id = 1L;
        when(repository.findById(id)).thenReturn(null);
        when(apiResponseFactory.getError(anyString())).thenReturn(new ApiResponse<>());

        ResponseEntity<ApiResponse<UsuarioDTO>> response = usuarioService.editarUsuario(id, new Usuario());

        assertEquals(BAD_REQUEST, response.getStatusCode());
        verify(repository, never()).save(any());
    }

    @Test
    @DisplayName("Deve retornar erro se o usuário for inválido")
    void editarUsuario_usuarioInvalido() {
        Long id = 1L;
        Usuario usuario = mock(Usuario.class);
        when(repository.findById(id)).thenReturn(usuario);
        when(usuario.isValido()).thenReturn(false);
        when(usuario.getMensagemValidacao()).thenReturn("Erro de validação");
        when(apiResponseFactory.getError(anyString())).thenReturn(new ApiResponse<>());

        ResponseEntity<ApiResponse<UsuarioDTO>> response = usuarioService.editarUsuario(id, new Usuario());

        assertEquals(BAD_REQUEST, response.getStatusCode());
        verify(repository, never()).save(any());
    }




    @Test
    @DisplayName("Deve filtrar o usuario com qualquer parte do nome ou email")
    void deveFiltrarUsuariosComSucesso() {
        // Arrange
        UsuarioDTO filtro = new UsuarioDTO(1l ,"Joao", "joao@teste.com");
        Pageable pageable = PageRequest.of(0, 10);
        Page<UsuarioDTO> page = new PageImpl<>(List.of(filtro));

        when(repository.filtrarUsuarios("Joao", "joao@teste.com", pageable)).thenReturn(page);

        // Act
        Page<UsuarioDTO> result = usuarioService.filtrarUsuarios(filtro, pageable);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getTotalElements());
        verify(repository).filtrarUsuarios("Joao", "joao@teste.com", pageable);
    }

    @Test
    @DisplayName("Em casos de usuario null não deve retornar nenhum usuario")
    void deveFiltrarUsuariosComCamposNulos() {
        // Arrange
        UsuarioDTO filtro = new UsuarioDTO(null, null, null);
        Pageable pageable = PageRequest.of(0, 10);
        Page<UsuarioDTO> page = new PageImpl<>(List.of());

        when(repository.filtrarUsuarios(null, null, pageable)).thenReturn(page);

        // Act
        Page<UsuarioDTO> result = usuarioService.filtrarUsuarios(filtro, pageable);

        // Assert
        assertNotNull(result);
        assertEquals(0, result.getTotalElements());
        verify(repository).filtrarUsuarios(null, null, pageable);
    }


    @Test
    @DisplayName("Busca feita na tabela de usuarios usando o idUsuario")
    void deveBuscarUsuarioComSucesso() {
        // Arrange
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNome("Maria");
        usuario.setEmail("maria@teste.com");

        when(repository.findById(1L)).thenReturn(usuario);

        // Act
        UsuarioDTO dto = usuarioService.buscaUsuario(1L);

        // Assert
        assertNotNull(dto);
        assertEquals("Maria", dto.nome());
        verify(repository).findById(1L);
    }

    @Test
    @DisplayName("Em casos de usuario inexistente deve persistir a mensagem correta")
    void deveRetornarNullQuandoUsuarioNaoExiste() {
        // Arrange
        when(repository.findById(99L)).thenReturn(null);

        // Act
        UsuarioDTO dto = usuarioService.buscaUsuario(99L);

        // Assert
        assertNull(dto);
        verify(repository).findById(99L);
    }


    @Test
    @DisplayName("Em casos de sucesso para gerar o token")
    void deveGerarTokenComSucesso() {
        // Arrange
        Usuario usuario = new Usuario();
        usuario.setEmail("teste@teste.com");
        usuario.setSenha("Pass@123");
        usuario.setNome("Teste");

        LoginRequestDto body = new LoginRequestDto("teste@teste.com", "Pass@123");

        when(repository.findByEmail("teste@teste.com")).thenReturn(usuario);
        when(apiResponseFactory.getSuccess(any(), anyString())).thenReturn(new ApiResponse<>());
        when(tokenService.generateToken(usuario)).thenReturn("fake-token");

        try (MockedStatic<StringUtils> utilities = mockStatic(StringUtils.class)) {
            utilities.when(() -> StringUtils.isNulo(usuario)).thenReturn(true);
            utilities.when(() -> StringUtils.isSenhaCorreta("Pass@123", "Pass@123")).thenReturn(true);

            // Act
            ResponseEntity<ApiResponse<ResponseDTO>> response = usuarioService.login(body);

            // Assert
            assertEquals(OK, response.getStatusCode());
            verify(tokenService).generateToken(usuario);
        }
    }


    @Test
    @DisplayName("Email ou senha incorretos não devem gerar o token e informar no corpo da requisição o erro")
    void deveRetornarErroQuandoUsuarioNaoEncontrado() {
        // Arrange
        LoginRequestDto body = new LoginRequestDto("naoexiste@teste.com", "123");
        when(repository.findByEmail("naoexiste@teste.com")).thenReturn(null);
        when(apiResponseFactory.getError(anyString())).thenReturn(new ApiResponse<>());

        // Act
        ResponseEntity<ApiResponse<ResponseDTO>> response = usuarioService.login(body);

        // Assert
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        verify(tokenService, never()).generateToken(any());
    }

}