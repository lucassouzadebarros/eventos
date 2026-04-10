package com.desafio.eventos.servico;

import com.desafio.eventos.dto.RequisicaoEvento;
import com.desafio.eventos.dto.RespostaEvento;
import com.desafio.eventos.entidade.Evento;
import com.desafio.eventos.excecao.EventoNaoEncontradoException;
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

    @Transactional(readOnly = true)
    public RespostaEvento buscarEventoPorId(Long id) {
        Evento evento = buscarEntidadeAtiva(id);
        return converterParaResposta(evento);
    }

    @Transactional
    public RespostaEvento criarEvento(RequisicaoEvento requisicao) {
        Evento evento = new Evento();
        preencherEvento(evento, requisicao);
        Evento salvo = eventoRepositorio.save(evento);
        return converterParaResposta(salvo);
    }

    @Transactional
    public RespostaEvento atualizarEvento(Long id, RequisicaoEvento requisicao) {
        Evento evento = buscarEntidadeAtiva(id);
        preencherEvento(evento, requisicao);
        Evento atualizado = eventoRepositorio.save(evento);
        return converterParaResposta(atualizado);
    }

    @Transactional
    public void excluirEvento(Long id) {
        Evento evento = buscarEntidadeAtiva(id);
        evento.setDeletado(true);
        eventoRepositorio.save(evento);
    }

    private Evento buscarEntidadeAtiva(Long id) {
        return eventoRepositorio.findByIdAndDeletadoFalse(id)
            .orElseThrow(() -> new EventoNaoEncontradoException(id));
    }

    private void preencherEvento(Evento evento, RequisicaoEvento requisicao) {
        evento.setTitulo(requisicao.titulo());
        evento.setDescricao(requisicao.descricao());
        evento.setDataHora(requisicao.dataHora());
        evento.setLocal(requisicao.local());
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
