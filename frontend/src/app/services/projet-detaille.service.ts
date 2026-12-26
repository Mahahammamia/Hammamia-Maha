import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { CrudService } from './crud.service';
import { ProjetDetaille } from '../models/projet-detaille.model';

@Injectable({ providedIn: 'root' })
export class ProjetDetailleService extends CrudService<ProjetDetaille> {
  protected override readonly resource = 'projet-detaille';

  assignToProjet(projetDetailleId: number, projetId: number): Observable<ProjetDetaille> {
    return this.http.put<ProjetDetaille>(`${this.api}/assign-projet/${projetDetailleId}/${projetId}`, {});
  }
}
