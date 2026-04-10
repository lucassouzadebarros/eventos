package com.desafio.eventos.excecao;

public class EventoNaoEncontradoException extends RuntimeException {

    public EventoNaoEncontradoException(Long id) {
        super("Evento com id " + id + " nao foi encontrado");
    }
}
