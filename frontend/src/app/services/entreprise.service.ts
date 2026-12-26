import { Injectable } from '@angular/core';
import { CrudService } from './crud.service';
import { Entreprise } from '../models/entreprise.model';

@Injectable({ providedIn: 'root' })
export class EntrepriseService extends CrudService<Entreprise> {
  protected override readonly resource = 'entreprise';
}
