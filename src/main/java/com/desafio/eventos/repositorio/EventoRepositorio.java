package com.desafio.eventos.repositorio;

import com.desafio.eventos.entidade.Evento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EventoRepositorio extends JpaRepository<Evento, Long> {

    Page<Evento> findByDeletadoFalse(Pageable pageable);

    Optional<Evento> findByIdAndDeletadoFalse(Long id);
}
