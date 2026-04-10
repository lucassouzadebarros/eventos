package com.desafio.eventos.dto;

import java.time.LocalDateTime;

public record RespostaEvento(
    Long id,
    String titulo,
    String descricao,
    LocalDateTime dataHora,
    String local
) {
}
