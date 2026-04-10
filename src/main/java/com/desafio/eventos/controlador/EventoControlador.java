package com.desafio.eventos.controlador;

import com.desafio.eventos.dto.RequisicaoEvento;
import com.desafio.eventos.dto.RespostaEvento;
import com.desafio.eventos.servico.EventoServico;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/events")
public class EventoControlador {

    private final EventoServico eventoServico;

    public EventoControlador(EventoServico eventoServico) {
        this.eventoServico = eventoServico;
    }

    @GetMapping
    public Page<RespostaEvento> listarEventos(@PageableDefault(size = 10) Pageable paginacao) {
        return eventoServico.listarEventos(paginacao);
    }

    @GetMapping("/{id}")
    public RespostaEvento buscarEventoPorId(@PathVariable Long id) {
        return eventoServico.buscarEventoPorId(id);
    }

    @PostMapping
    public ResponseEntity<RespostaEvento> criarEvento(@Valid @RequestBody RequisicaoEvento requisicao) {
        RespostaEvento resposta = eventoServico.criarEvento(requisicao);
        return ResponseEntity.status(HttpStatus.CREATED).body(resposta);
    }

    @PutMapping("/{id}")
    public RespostaEvento atualizarEvento(@PathVariable Long id, @Valid @RequestBody RequisicaoEvento requisicao) {
        return eventoServico.atualizarEvento(id, requisicao);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluirEvento(@PathVariable Long id) {
        eventoServico.excluirEvento(id);
    }
}
