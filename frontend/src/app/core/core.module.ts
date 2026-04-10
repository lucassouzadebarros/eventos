import { NgModule, Optional, SkipSelf } from '@angular/core';

import { EventosApiService } from './services/eventos-api.service';

@NgModule({
  providers: [EventosApiService]
})
export class CoreModule {
  constructor(@Optional() @SkipSelf() parentModule?: CoreModule) {
    if (parentModule) {
      throw new Error('CoreModule deve ser importado apenas uma vez.');
    }
  }
}
