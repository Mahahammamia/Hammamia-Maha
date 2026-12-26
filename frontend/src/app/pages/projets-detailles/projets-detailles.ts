import { Component, inject, signal } from '@angular/core';
import { DecimalPipe } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { CrudPage } from '../crud-page';
import { ProjetDetailleService } from '../../services/projet-detaille.service';
import { ProjetService } from '../../services/projet.service';
import { ProjetDetaille } from '../../models/projet-detaille.model';
import { Projet } from '../../models/projet.model';

@Component({
  selector: 'app-projets-detailles',
  imports: [FormsModule, DecimalPipe],
  templateUrl: './projets-detailles.html',
  styleUrl: './projets-detailles.css'
})
export class ProjetsDetaillesComponent extends CrudPage<ProjetDetaille> {
  protected override readonly service = inject(ProjetDetailleService);
  private readonly projetService = inject(ProjetService);
  protected override readonly deleteMessage = 'Supprimer ce projet détaillé ?';

  readonly projetsDetailles = this.items;
  readonly projets = signal<Projet[]>([]);
  readonly selectedProjetId = signal<number | null>(null);

  override ngOnInit(): void {
    super.ngOnInit();
    this.projetService.getAll().subscribe(data => this.projets.set(data));
  }

  override openAdd(): void {
    super.openAdd();
    this.selectedProjetId.set(null);
  }

  override edit(projetDetaille: ProjetDetaille): void {
    super.edit(projetDetaille);
    this.selectedProjetId.set(projetDetaille.projet?.id ?? null);
  }

  protected override emptyItem(): ProjetDetaille {
    return { description: '', technologie: '', coutProvisoire: 0, dateDebut: '' };
  }

  protected override toPayload(projetDetaille: ProjetDetaille): ProjetDetaille {
    const projetId = this.selectedProjetId();
    return { ...projetDetaille, projet: projetId ? { id: projetId } : undefined };
  }
}
