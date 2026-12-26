import { TestBed } from '@angular/core/testing';
import { of } from 'rxjs';
import { Entreprise } from '../../models/entreprise.model';
import { Equipe } from '../../models/equipe.model';
import { EntrepriseService } from '../../services/entreprise.service';
import { EquipeService } from '../../services/equipe.service';
import { EquipesComponent } from './equipes';

const equipes: Equipe[] = [{ id: 1, nom: 'Equipe A', specialite: 'Backend', entreprise: { id: 5, nom: 'Esprit' } }];
const entreprises: Entreprise[] = [{ id: 5, nom: 'Esprit', adresse: 'Tunis' }];

function createServiceMock() {
  return {
    getAll: vi.fn(() => of(equipes)),
    add: vi.fn(() => of(equipes[0])),
    update: vi.fn(() => of(equipes[0])),
    delete: vi.fn(() => of(undefined)),
  };
}

describe('EquipesComponent', () => {
  let service: ReturnType<typeof createServiceMock>;
  let component: EquipesComponent;

  beforeEach(async () => {
    service = createServiceMock();
    await TestBed.configureTestingModule({
      imports: [EquipesComponent],
      providers: [
        { provide: EquipeService, useValue: service },
        { provide: EntrepriseService, useValue: { getAll: vi.fn(() => of(entreprises)) } },
      ],
    }).compileComponents();
    const fixture = TestBed.createComponent(EquipesComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('charge les equipes et les entreprises au demarrage', () => {
    expect(component.equipes()).toEqual(equipes);
    expect(component.entreprises()).toEqual(entreprises);
  });

  it('openAdd vide le formulaire et l entreprise selectionnee', () => {
    component.selectedEntrepriseId.set(5);
    component.openAdd();
    expect(component.current()).toEqual({ nom: '', specialite: '' });
    expect(component.selectedEntrepriseId()).toBeNull();
  });

  it('edit selectionne l entreprise de l equipe', () => {
    component.edit(equipes[0]);
    expect(component.selectedEntrepriseId()).toBe(5);
  });

  it('edit sans entreprise ne selectionne rien', () => {
    component.edit({ id: 2, nom: 'Equipe B', specialite: 'Frontend' });
    expect(component.selectedEntrepriseId()).toBeNull();
  });

  it('save envoie l entreprise selectionnee', () => {
    component.openAdd();
    component.update('nom', 'Equipe C');
    component.selectedEntrepriseId.set(5);
    component.save();
    expect(service.add).toHaveBeenCalledWith({ nom: 'Equipe C', specialite: '', entreprise: { id: 5 } });
  });

  it('save sans entreprise envoie entreprise undefined', () => {
    component.openAdd();
    component.save();
    expect(service.add).toHaveBeenCalledWith({ nom: '', specialite: '', entreprise: undefined });
  });
});
