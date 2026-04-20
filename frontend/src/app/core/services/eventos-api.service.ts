import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

import { EventoFormulario } from '../../features/eventos/modelos/evento-formulario';
import { Evento } from '../../features/eventos/modelos/evento.model';
import { Pagina } from '../../features/eventos/modelos/pagina.model';

@Injectable()
export class EventosApiService {
  private readonly apiUrl = '/api/events';

  constructor(private readonly http: HttpClient) {}

  listar(pagina: number, tamanho: number): Observable<Pagina<Evento>> {
    return this.http.get<Pagina<Evento>>(`${this.apiUrl}?page=${pagina}&size=${tamanho}`);
  }

  buscarPorId(id: number): Observable<Evento> {
    return this.http.get<Evento>(`${this.apiUrl}/${id}`);
  }

  criar(dados: EventoFormulario): Observable<Evento> {
    return this.http.post<Evento>(this.apiUrl, dados);
  }

  atualizar(id: number, dados: EventoFormulario): Observable<Evento> {
    return this.http.put<Evento>(`${this.apiUrl}/${id}`, dados);
  }

  excluir(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
