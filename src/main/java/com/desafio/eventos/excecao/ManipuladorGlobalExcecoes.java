package com.desafio.eventos.excecao;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;

@RestControllerAdvice
public class ManipuladorGlobalExcecoes {

    @ExceptionHandler(EventoNaoEncontradoException.class)
    public ResponseEntity<RespostaErro> tratarEventoNaoEncontrado(EventoNaoEncontradoException ex) {
        RespostaErro resposta = new RespostaErro(
            LocalDateTime.now(),
            HttpStatus.NOT_FOUND.value(),
            HttpStatus.NOT_FOUND.getReasonPhrase(),
            List.of(ex.getMessage())
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(resposta);
    }
}
