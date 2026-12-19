package com.escalaelderly.api;

/** Contrato canônico do Cuidador (ADR-012), igual ao src/types/cuidador.ts do frontend. */
public record Cuidador(
        Long id,
        String nome,
        StatusCuidador status,
        String turno,
        String quarto,
        String telefone) {}