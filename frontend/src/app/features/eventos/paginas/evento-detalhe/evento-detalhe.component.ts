import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';

import { EventosApiService } from '../../../../core/services/eventos-api.service';
import { Evento } from '../../modelos/evento.model';

@Component({
  selector: 'app-evento-detalhe',
  templateUrl: './evento-detalhe.component.html',
  styleUrl: './evento-detalhe.component.css'
})
export class EventoDetalheComponent implements OnInit {
  evento?: Evento;
  carregando = false;
  mensagemErro = '';

  constructor(
    private readonly route: ActivatedRoute,
    private readonly router: Router,
    private readonly eventosApiService: EventosApiService
  ) {}

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    if (!id) {
      this.router.navigate(['/events']);
      return;
    }

    this.carregando = true;
    this.eventosApiService.buscarPorId(id).subscribe({
      next: (resposta) => {
        this.evento = resposta;
        this.carregando = false;
      },
      error: () => {
        this.mensagemErro = 'Nao foi possivel carregar os detalhes do evento.';
        this.carregando = false;
      }
    });
  }

  formatarData(dataHora: string): string {
    return new Date(dataHora).toLocaleString('pt-BR');
  }
}
