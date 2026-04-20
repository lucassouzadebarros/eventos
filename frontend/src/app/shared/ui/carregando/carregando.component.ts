import { Component, Input } from '@angular/core';

@Component({
  selector: 'app-carregando',
  templateUrl: './carregando.component.html'
})
export class CarregandoComponent {
  @Input() mensagem = 'Carregando...';
}
