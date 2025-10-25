package com.VMTecnologia.usuarios.api.model;

import com.VMTecnologia.usuarios.api.utils.ResponseMessages;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Email {
    String emailDestino;
    String assunto;
    String mensagem;


}
