package com.desafio.eventos.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record RequisicaoEvento(
    @NotBlank(message = "O titulo e obrigatorio")
    @Size(max = 100, message = "O titulo deve ter no maximo 100 caracteres")
    String titulo,

    @NotBlank(message = "A descricao e obrigatoria")
    @Size(max = 1000, message = "A descricao deve ter no maximo 1000 caracteres")
    String descricao,

    @NotNull(message = "A data e hora do evento e obrigatoria")
    @FutureOrPresent(message = "A data e hora do evento deve ser no presente ou no futuro")
    LocalDateTime dataHora,

    @NotBlank(message = "O local e obrigatorio")
    @Size(max = 200, message = "O local deve ter no maximo 200 caracteres")
    String local
) {
}
