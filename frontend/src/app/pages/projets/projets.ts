import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CrudPage } from '../crud-page';
import { ProjetService } from '../../services/projet.service';
import { Projet } from '../../models/projet.model';

@Component({
  selector: 'app-projets',
  imports: [FormsModule],
  templateUrl: './projets.html',
  styleUrl: './projets.css'
})
export class ProjetsComponent extends CrudPage<Projet> {
  protected override readonly service = inject(ProjetService);
  protected override readonly deleteMessage = 'Supprimer ce projet ?';

  readonly projets = this.items;

  protected override emptyItem(): Projet {
    return { sujet: '' };
  }
}
