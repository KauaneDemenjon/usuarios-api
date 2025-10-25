package com.VMTecnologia.usuarios.api.utils;

public final class ResponseMessages {

    // Evita instanciar a classe
    private ResponseMessages() {
        throw new UnsupportedOperationException("Esta é uma classe utilitária e não deve ser instanciada.");
    }

// MENSAGENS DE SUCESSO

    public static final String USUARIO_CADASTRADO_SUCESSO = "Usuário cadastrado com sucesso.";
    public static final String MSG_USUARIO_CADASTRADO = "Cadastro realizado com sucesso! Bem-vindo(a) ao sistema.";
    public static final String MSG_USUARIO_EDITADO = "Dados atualizados com sucesso! Suas alterações foram salvas.";
    public static final String EMAIL_ENVIADO_SUCESSO = "E-mail enviado com sucesso.";
    public static final String TOKEN_SUCESSO = "Token atualizado com sucesso.";

// MENSAGENS DE ERRO

    public static final String USUARIO_NAO_ENCONTRADO = "Usuário não encontrado.";
    public static final String EMAIL_NAO_ENVIADO = "Não foi possível enviar o e-mail: ";
    public static final String TOKEN_ERRO = "Não foi possível gerar o token. Senha ou e-mail incorretos.";

// MENSAGENS DE VALIDAÇÃO

    public static final String USUARIO_NOME_VAZIO = "O nome não pode estar vazio.";
    public static final String EMAIL_INVALIDO = "O e-mail informado é inválido.";
    public static final String SENHA_FRACA = "A senha deve conter pelo menos 8 caracteres, incluindo letras maiúsculas, minúsculas, números e caracteres especiais.";
    public static final String EMAIL_EM_USO = "E-mail já cadastrado: ";

// ASSUNTOS DE E-MAIL

    public static final String ASSUNTO_CADASTRO = "Confirmação de cadastro";
    public static final String ASSUNTO_EDICAO = "Confirmação de edição de cadastro";

}
