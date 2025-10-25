package com.VMTecnologia.usuarios.api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class EntidadePadrao<T> implements ValidacaoPadrao {

    @JsonIgnore
    private String mensagemValidacao;

    @Override
    public String getMensagemValidacao() {
        return mensagemValidacao;
    }

    public void setMensagemValidacao(String mensagemValidacao) {
        this.mensagemValidacao = mensagemValidacao;
    }
}
