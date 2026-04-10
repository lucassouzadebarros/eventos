package com.desafio.eventos.servico;

import com.desafio.eventos.dto.RespostaEvento;
import com.desafio.eventos.entidade.Evento;
import com.desafio.eventos.repositorio.EventoRepositorio;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EventoServico {

    private final EventoRepositorio eventoRepositorio;

    public EventoServico(EventoRepositorio eventoRepositorio) {
        this.eventoRepositorio = eventoRepositorio;
    }

    @Transactional(readOnly = true)
    public Page<RespostaEvento> listarEventos(Pageable pageable) {
        return eventoRepositorio.findByDeletadoFalse(pageable)
            .map(this::converterParaResposta);
    }

    private RespostaEvento converterParaResposta(Evento evento) {
        return new RespostaEvento(
            evento.getId(),
            evento.getTitulo(),
            evento.getDescricao(),
            evento.getDataHora(),
            evento.getLocal()
        );
    }
}
