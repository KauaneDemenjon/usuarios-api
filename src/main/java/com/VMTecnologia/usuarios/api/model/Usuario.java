package com.VMTecnologia.usuarios.api.model;

import com.VMTecnologia.usuarios.api.model.dto.response.ApiResponse;
import com.VMTecnologia.usuarios.api.utils.ResponseMessages;
import com.VMTecnologia.usuarios.api.utils.StringUtils;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "usuario")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Usuario extends EntidadePadrao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String senha;

    @Override
    public boolean isValido(){
        if(StringUtils.isNullOrBlank(nome)) {
            setMensagemValidacao(ResponseMessages.USUARIO_NOME_VAZIO);
            return false;
        }

        if(!StringUtils.isEmailValido(email)) {
            setMensagemValidacao(ResponseMessages.EMAIL_INVALIDO);
            return false;
        }

        if(!StringUtils.isSenhaValida(senha)){
            setMensagemValidacao(ResponseMessages.SENHA_FRACA);
            return false;
        }

        return true;
    }
}
