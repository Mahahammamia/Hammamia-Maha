import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { CrudService } from './crud.service';
import { Equipe } from '../models/equipe.model';

@Injectable({ providedIn: 'root' })
export class EquipeService extends CrudService<Equipe> {
  protected override readonly resource = 'equipe';

  assignToEntreprise(equipeId: number, entrepriseId: number): Observable<Equipe> {
    return this.http.put<Equipe>(`${this.api}/assign-entreprise/${equipeId}/${entrepriseId}`, {});
  }
}
