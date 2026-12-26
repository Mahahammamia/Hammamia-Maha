import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CrudPage } from '../crud-page';
import { EquipeService } from '../../services/equipe.service';
import { EntrepriseService } from '../../services/entreprise.service';
import { Equipe } from '../../models/equipe.model';
import { Entreprise } from '../../models/entreprise.model';

@Component({
  selector: 'app-equipes',
  imports: [FormsModule],
  templateUrl: './equipes.html',
  styleUrl: './equipes.css'
})
export class EquipesComponent extends CrudPage<Equipe> {
  protected override readonly service = inject(EquipeService);
  private readonly entrepriseService = inject(EntrepriseService);
  protected override readonly deleteMessage = 'Supprimer cette équipe ?';

  readonly equipes = this.items;
  readonly entreprises = signal<Entreprise[]>([]);
  readonly selectedEntrepriseId = signal<number | null>(null);

  override ngOnInit(): void {
    super.ngOnInit();
    this.entrepriseService.getAll().subscribe(data => this.entreprises.set(data));
  }

  override openAdd(): void {
    super.openAdd();
    this.selectedEntrepriseId.set(null);
  }

  override edit(equipe: Equipe): void {
    super.edit(equipe);
    this.selectedEntrepriseId.set(equipe.entreprise?.id ?? null);
  }

  protected override emptyItem(): Equipe {
    return { nom: '', specialite: '' };
  }

  protected override toPayload(equipe: Equipe): Equipe {
    const entrepriseId = this.selectedEntrepriseId();
    return { ...equipe, entreprise: entrepriseId ? { id: entrepriseId } : undefined };
  }
}
