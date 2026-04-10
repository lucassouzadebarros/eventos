package com.desafio.eventos.excecao;

import java.time.LocalDateTime;
import java.util.List;

public record RespostaErro(
    LocalDateTime dataHora,
    int status,
    String erro,
    List<String> mensagens
) {
}
