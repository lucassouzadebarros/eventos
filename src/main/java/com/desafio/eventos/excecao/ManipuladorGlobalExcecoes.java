package com.desafio.eventos.excecao;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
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

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<RespostaErro> tratarErroValidacao(MethodArgumentNotValidException ex) {
        List<String> mensagens = ex.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(this::formatarMensagemCampo)
            .toList();

        return montarResposta(HttpStatus.BAD_REQUEST, mensagens);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<RespostaErro> tratarErroGenerico(Exception ex) {
        return montarResposta(HttpStatus.INTERNAL_SERVER_ERROR, List.of("Ocorreu um erro interno na aplicacao"));
    }

    private String formatarMensagemCampo(FieldError erro) {
        return erro.getField() + ": " + erro.getDefaultMessage();
    }

    private ResponseEntity<RespostaErro> montarResposta(HttpStatus status, List<String> mensagens) {
        RespostaErro resposta = new RespostaErro(
            LocalDateTime.now(),
            status.value(),
            status.getReasonPhrase(),
            mensagens
        );

        return ResponseEntity.status(status).body(resposta);
    }
}
