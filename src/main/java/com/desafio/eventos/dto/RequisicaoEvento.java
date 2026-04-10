package com.desafio.eventos.dto;

import java.time.LocalDateTime;

public record RequisicaoEvento(
    String titulo,
    String descricao,
    LocalDateTime dataHora,
    String local
) {
}
