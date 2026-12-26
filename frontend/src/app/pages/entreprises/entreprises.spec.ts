import { TestBed } from '@angular/core/testing';
import { of } from 'rxjs';
import { Entreprise } from '../../models/entreprise.model';
import { EntrepriseService } from '../../services/entreprise.service';
import { EntreprisesComponent } from './entreprises';

const data: Entreprise[] = [{ id: 1, nom: 'Esprit', adresse: 'Tunis' }];

function createServiceMock() {
  return {
    getAll: vi.fn(() => of(data)),
    add: vi.fn(() => of(data[0])),
    update: vi.fn(() => of(data[0])),
    delete: vi.fn(() => of(undefined)),
  };
}

describe('EntreprisesComponent', () => {
  let service: ReturnType<typeof createServiceMock>;
  let component: EntreprisesComponent;

  beforeEach(async () => {
    service = createServiceMock();
    await TestBed.configureTestingModule({
      imports: [EntreprisesComponent],
      providers: [{ provide: EntrepriseService, useValue: service }],
    }).compileComponents();
    const fixture = TestBed.createComponent(EntreprisesComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  afterEach(() => vi.restoreAllMocks());

  it('charge les entreprises au demarrage', () => {
    expect(service.getAll).toHaveBeenCalled();
    expect(component.entreprises()).toEqual(data);
  });

  it('openAdd ouvre un formulaire vide en mode ajout', () => {
    component.openAdd();
    expect(component.showForm()).toBe(true);
    expect(component.editMode()).toBe(false);
    expect(component.current()).toEqual({ nom: '', adresse: '' });
  });

  it('edit ouvre le formulaire avec une copie de l entreprise', () => {
    component.edit(data[0]);
    expect(component.editMode()).toBe(true);
    expect(component.current()).toEqual(data[0]);
    expect(component.current()).not.toBe(data[0]);
  });

  it('update modifie un champ du formulaire', () => {
    component.openAdd();
    component.update('nom', 'Sofrecom');
    expect(component.current().nom).toBe('Sofrecom');
  });

  it('save appelle add en mode ajout puis ferme le formulaire', () => {
    component.openAdd();
    component.update('nom', 'Sofrecom');
    component.save();
    expect(service.add).toHaveBeenCalledWith({ nom: 'Sofrecom', adresse: '' });
    expect(component.showForm()).toBe(false);
  });

  it('save appelle update en mode modification', () => {
    component.edit(data[0]);
    component.save();
    expect(service.update).toHaveBeenCalledWith(data[0]);
  });

  it('delete supprime apres confirmation', () => {
    vi.spyOn(window, 'confirm').mockReturnValue(true);
    component.delete(1);
    expect(service.delete).toHaveBeenCalledWith(1);
  });

  it('delete ne fait rien si l utilisateur annule', () => {
    vi.spyOn(window, 'confirm').mockReturnValue(false);
    component.delete(1);
    expect(service.delete).not.toHaveBeenCalled();
  });

  it('cancel ferme le formulaire', () => {
    component.openAdd();
    component.cancel();
    expect(component.showForm()).toBe(false);
  });
});
