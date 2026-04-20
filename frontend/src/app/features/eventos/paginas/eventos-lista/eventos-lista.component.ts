import { Component, OnInit } from '@angular/core';

import { EventosApiService } from '../../../../core/services/eventos-api.service';
import { Evento } from '../../modelos/evento.model';

@Component({
  selector: 'app-eventos-lista',
  templateUrl: './eventos-lista.component.html',
  styleUrl: './eventos-lista.component.css'
})
export class EventosListaComponent implements OnInit {
  eventos: Evento[] = [];
  carregando = false;
  mensagemErro = '';
  paginaAtual = 0;
  tamanhoPagina = 5;
  totalPaginas = 0;
  totalElementos = 0;

  constructor(private readonly eventosApiService: EventosApiService) {}

  ngOnInit(): void {
    this.carregarPagina();
  }

  carregarPagina(pagina: number = this.paginaAtual): void {
    this.carregando = true;
    this.mensagemErro = '';

    this.eventosApiService.listar(pagina, this.tamanhoPagina).subscribe({
      next: (resposta) => {
        this.eventos = resposta.content;
        this.paginaAtual = resposta.number;
        this.totalPaginas = resposta.totalPages;
        this.totalElementos = resposta.totalElements;
        this.carregando = false;
      },
      error: () => {
        this.mensagemErro = 'Nao foi possivel carregar a lista de eventos.';
        this.carregando = false;
      }
    });
  }

  excluir(id: number): void {
    const confirmou = window.confirm('Deseja realmente excluir este evento?');
    if (!confirmou) {
      return;
    }

    this.eventosApiService.excluir(id).subscribe({
      next: () => {
        const paginaAjustada =
          this.eventos.length === 1 && this.paginaAtual > 0 ? this.paginaAtual - 1 : this.paginaAtual;
        this.carregarPagina(paginaAjustada);
      },
      error: () => {
        this.mensagemErro = 'Nao foi possivel excluir o evento.';
      }
    });
  }

  paginaAnterior(): void {
    if (this.paginaAtual > 0) {
      this.carregarPagina(this.paginaAtual - 1);
    }
  }

  proximaPagina(): void {
    if (this.paginaAtual + 1 < this.totalPaginas) {
      this.carregarPagina(this.paginaAtual + 1);
    }
  }

  formatarData(dataHora: string): string {
    return new Date(dataHora).toLocaleString('pt-BR');
  }
}
