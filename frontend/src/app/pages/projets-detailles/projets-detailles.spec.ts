import { TestBed } from '@angular/core/testing';
import { of } from 'rxjs';
import { Projet } from '../../models/projet.model';
import { ProjetDetaille } from '../../models/projet-detaille.model';
import { ProjetDetailleService } from '../../services/projet-detaille.service';
import { ProjetService } from '../../services/projet.service';
import { ProjetsDetaillesComponent } from './projets-detailles';

const details: ProjetDetaille[] = [
  { id: 1, description: 'Pipeline', technologie: 'Jenkins', coutProvisoire: 1500, dateDebut: '2026-12-01', projet: { id: 3 } },
];
const projets: Projet[] = [{ id: 3, sujet: 'DevOps' }];

function createServiceMock() {
  return {
    getAll: vi.fn(() => of(details)),
    add: vi.fn(() => of(details[0])),
    update: vi.fn(() => of(details[0])),
    delete: vi.fn(() => of(undefined)),
  };
}

describe('ProjetsDetaillesComponent', () => {
  let service: ReturnType<typeof createServiceMock>;
  let component: ProjetsDetaillesComponent;

  beforeEach(async () => {
    service = createServiceMock();
    await TestBed.configureTestingModule({
      imports: [ProjetsDetaillesComponent],
      providers: [
        { provide: ProjetDetailleService, useValue: service },
        { provide: ProjetService, useValue: { getAll: vi.fn(() => of(projets)) } },
      ],
    }).compileComponents();
    const fixture = TestBed.createComponent(ProjetsDetaillesComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('charge les projets detailles et les projets au demarrage', () => {
    expect(component.projetsDetailles()).toEqual(details);
    expect(component.projets()).toEqual(projets);
  });

  it('openAdd prepare un projet detaille vide', () => {
    component.selectedProjetId.set(3);
    component.openAdd();
    expect(component.current()).toEqual({ description: '', technologie: '', coutProvisoire: 0, dateDebut: '' });
    expect(component.selectedProjetId()).toBeNull();
  });

  it('edit selectionne le projet lie', () => {
    component.edit(details[0]);
    expect(component.selectedProjetId()).toBe(3);
  });

  it('edit sans projet ne selectionne rien', () => {
    component.edit({ id: 2, description: 'X', technologie: 'Y', coutProvisoire: 0, dateDebut: '' });
    expect(component.selectedProjetId()).toBeNull();
  });

  it('save en modification envoie le projet selectionne', () => {
    component.edit(details[0]);
    component.update('coutProvisoire', 2000);
    component.save();
    expect(service.update).toHaveBeenCalledWith({ ...details[0], coutProvisoire: 2000, projet: { id: 3 } });
  });

  it('save sans projet envoie projet undefined', () => {
    component.openAdd();
    component.save();
    expect(service.add).toHaveBeenCalledWith({
      description: '', technologie: '', coutProvisoire: 0, dateDebut: '', projet: undefined,
    });
  });
});
