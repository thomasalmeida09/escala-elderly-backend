package com.escalaelderly.api;

import com.fasterxml.jackson.annotation.JsonValue;

/** Os únicos status válidos de um cuidador (ADR-012). */
public enum StatusCuidador {
    PRESENTE("Presente"),
    FALTOU("Faltou"),
    FOLGA("Folga"),
    COBERTURA("Cobertura");

    private final String valor;

    StatusCuidador(String valor) {
        this.valor = valor;
    }

    /** Valor que aparece no JSON: "Presente", e não "PRESENTE". */
    @JsonValue
    public String getValor() {
        return valor;
    }
}