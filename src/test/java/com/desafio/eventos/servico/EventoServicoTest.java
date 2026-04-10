package com.desafio.eventos.servico;

import com.desafio.eventos.dto.RequisicaoEvento;
import com.desafio.eventos.dto.RespostaEvento;
import com.desafio.eventos.entidade.Evento;
import com.desafio.eventos.excecao.EventoNaoEncontradoException;
import com.desafio.eventos.repositorio.EventoRepositorio;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EventoServicoTest {

    @Mock
    private EventoRepositorio eventoRepositorio;

    @InjectMocks
    private EventoServico eventoServico;

    @Test
    void deveCriarEventoComDadosInformados() {
        RequisicaoEvento requisicao = new RequisicaoEvento(
            "Workshop Java",
            "Encontro pratico sobre Spring Boot",
            LocalDateTime.now().plusDays(2),
            "Sao Paulo"
        );

        when(eventoRepositorio.save(any(Evento.class))).thenAnswer(invocation -> {
            Evento evento = invocation.getArgument(0);
            evento.setId(1L);
            return evento;
        });

        RespostaEvento resposta = eventoServico.criarEvento(requisicao);

        assertThat(resposta.id()).isEqualTo(1L);
        assertThat(resposta.titulo()).isEqualTo("Workshop Java");
        assertThat(resposta.local()).isEqualTo("Sao Paulo");
    }

    @Test
    void deveAtualizarEventoExistente() {
        Evento evento = new Evento();
        evento.setId(7L);
        evento.setTitulo("Titulo antigo");
        evento.setDescricao("Descricao antiga");
        evento.setDataHora(LocalDateTime.now().plusDays(1));
        evento.setLocal("Local antigo");

        RequisicaoEvento requisicao = new RequisicaoEvento(
            "Titulo novo",
            "Descricao nova",
            LocalDateTime.now().plusDays(3),
            "Novo local"
        );

        when(eventoRepositorio.findByIdAndDeletadoFalse(7L)).thenReturn(Optional.of(evento));
        when(eventoRepositorio.save(any(Evento.class))).thenAnswer(invocation -> invocation.getArgument(0));

        RespostaEvento resposta = eventoServico.atualizarEvento(7L, requisicao);

        assertThat(resposta.id()).isEqualTo(7L);
        assertThat(resposta.titulo()).isEqualTo("Titulo novo");
        assertThat(resposta.descricao()).isEqualTo("Descricao nova");
        assertThat(resposta.local()).isEqualTo("Novo local");
    }

    @Test
    void deveMarcarEventoComoDeletadoNoSoftDelete() {
        Evento evento = new Evento();
        evento.setId(3L);
        evento.setDeletado(false);

        when(eventoRepositorio.findByIdAndDeletadoFalse(3L)).thenReturn(Optional.of(evento));
        when(eventoRepositorio.save(any(Evento.class))).thenAnswer(invocation -> invocation.getArgument(0));

        eventoServico.excluirEvento(3L);

        ArgumentCaptor<Evento> captor = ArgumentCaptor.forClass(Evento.class);
        verify(eventoRepositorio, times(1)).save(captor.capture());
        assertThat(captor.getValue().isDeletado()).isTrue();
    }

    @Test
    void deveLancarExcecaoQuandoEventoNaoExistir() {
        when(eventoRepositorio.findByIdAndDeletadoFalse(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> eventoServico.buscarEventoPorId(99L))
            .isInstanceOf(EventoNaoEncontradoException.class)
            .hasMessageContaining("99");
    }
}
