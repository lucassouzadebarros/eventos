import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { EventoDetalheComponent } from './paginas/evento-detalhe/evento-detalhe.component';
import { EventoFormularioComponent } from './paginas/evento-formulario/evento-formulario.component';
import { EventosListaComponent } from './paginas/eventos-lista/eventos-lista.component';

const routes: Routes = [
  { path: '', component: EventosListaComponent },
  { path: 'new', component: EventoFormularioComponent },
  { path: ':id/edit', component: EventoFormularioComponent },
  { path: ':id', component: EventoDetalheComponent }
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class EventosRoutingModule {}
