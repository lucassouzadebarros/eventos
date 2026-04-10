import { Component, OnInit } from '@angular/core';
import { FormBuilder, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';

import { EventosApiService } from '../../../../core/services/eventos-api.service';
import { Evento } from '../../modelos/evento.model';

@Component({
  selector: 'app-evento-formulario',
  templateUrl: './evento-formulario.component.html',
  styleUrl: './evento-formulario.component.css'
})
export class EventoFormularioComponent implements OnInit {
  carregando = false;
  salvando = false;
  mensagemErro = '';
  modoEdicao = false;
  eventoId?: number;

  formulario = this.formBuilder.group({
    titulo: ['', [Validators.required, Validators.maxLength(100)]],
    descricao: ['', [Validators.required, Validators.maxLength(1000)]],
    dataHora: ['', [Validators.required]],
    local: ['', [Validators.required, Validators.maxLength(200)]]
  });

  constructor(
    private readonly formBuilder: FormBuilder,
    private readonly route: ActivatedRoute,
    private readonly router: Router,
    private readonly eventosApiService: EventosApiService
  ) {}

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (!id) {
      return;
    }

    this.modoEdicao = true;
    this.eventoId = Number(id);
    this.carregarEvento(this.eventoId);
  }

  salvar(): void {
    if (this.formulario.invalid) {
      this.formulario.markAllAsTouched();
      return;
    }

    this.salvando = true;
    this.mensagemErro = '';
    const dados = this.formulario.getRawValue() as {
      titulo: string;
      descricao: string;
      dataHora: string;
      local: string;
    };

    const requisicao = this.modoEdicao && this.eventoId
      ? this.eventosApiService.atualizar(this.eventoId, dados)
      : this.eventosApiService.criar(dados);

    requisicao.subscribe({
      next: (evento) => {
        this.salvando = false;
        this.router.navigate(['/events', evento.id]);
      },
      error: (erro) => {
        const mensagens = erro?.error?.mensagens;
        this.mensagemErro = Array.isArray(mensagens) ? mensagens.join(' | ') : 'Nao foi possivel salvar o evento.';
        this.salvando = false;
      }
    });
  }

  private carregarEvento(id: number): void {
    this.carregando = true;
    this.eventosApiService.buscarPorId(id).subscribe({
      next: (evento) => {
        this.preencherFormulario(evento);
        this.carregando = false;
      },
      error: () => {
        this.mensagemErro = 'Nao foi possivel carregar o evento para edicao.';
        this.carregando = false;
      }
    });
  }

  private preencherFormulario(evento: Evento): void {
    this.formulario.patchValue({
      titulo: evento.titulo,
      descricao: evento.descricao,
      dataHora: evento.dataHora.slice(0, 16),
      local: evento.local
    });
  }
}
