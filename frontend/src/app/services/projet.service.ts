import { Injectable } from '@angular/core';
import { CrudService } from './crud.service';
import { Projet } from '../models/projet.model';

@Injectable({ providedIn: 'root' })
export class ProjetService extends CrudService<Projet> {
  protected override readonly resource = 'projet';
}
