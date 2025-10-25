package com.VMTecnologia.usuarios.api.utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.regex.Pattern;

public class StringUtils {

    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public static boolean isNullOrBlank(String valor){
        return valor == null || valor.isBlank();
    }

    public static boolean isEmailValido(String valor) {
        if (valor == null || valor.isBlank()) return false;

        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return Pattern.matches(regex, valor);
    }

    public static boolean isSenhaValida(String valor) {
        if (valor == null || valor.isBlank()) return false;

        //Regex para senha forte, exemplo: Pass@123
        String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&._#\\-])[A-Za-z\\d@$!%*?&._#\\-]{8,}$";
        return Pattern.matches(regex, valor);
    }

    public static String codificaSenha(String valor){
        return passwordEncoder.encode(valor);
    }

    public static boolean isNulo(Object objeto){
        return objeto != null;
    }

    public static boolean isSenhaCorreta (String senhaBanco, String senhaParametro){
        return passwordEncoder.matches(senhaParametro, senhaBanco);
    }
}
