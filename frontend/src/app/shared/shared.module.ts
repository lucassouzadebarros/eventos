import { CommonModule } from '@angular/common';
import { NgModule } from '@angular/core';
import { RouterModule } from '@angular/router';

import { CabecalhoComponent } from './ui/cabecalho/cabecalho.component';
import { CarregandoComponent } from './ui/carregando/carregando.component';

@NgModule({
  declarations: [CabecalhoComponent, CarregandoComponent],
  imports: [CommonModule, RouterModule],
  exports: [CommonModule, RouterModule, CabecalhoComponent, CarregandoComponent]
})
export class SharedModule {}
