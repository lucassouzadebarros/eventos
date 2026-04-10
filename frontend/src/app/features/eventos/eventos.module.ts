import { NgModule } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';

import { SharedModule } from '../../shared/shared.module';
import { EventosRoutingModule } from './eventos-routing.module';
import { EventoDetalheComponent } from './paginas/evento-detalhe/evento-detalhe.component';
import { EventoFormularioComponent } from './paginas/evento-formulario/evento-formulario.component';
import { EventosListaComponent } from './paginas/eventos-lista/eventos-lista.component';

@NgModule({
  declarations: [EventosListaComponent, EventoDetalheComponent, EventoFormularioComponent],
  imports: [SharedModule, ReactiveFormsModule, EventosRoutingModule]
})
export class EventosModule {}
