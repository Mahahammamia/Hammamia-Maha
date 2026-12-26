import { TestBed } from '@angular/core/testing';
import { of } from 'rxjs';
import { Projet } from '../../models/projet.model';
import { ProjetService } from '../../services/projet.service';
import { ProjetsComponent } from './projets';

const data: Projet[] = [{ id: 1, sujet: 'DevOps' }];

function createServiceMock() {
  return {
    getAll: vi.fn(() => of(data)),
    add: vi.fn(() => of(data[0])),
    update: vi.fn(() => of(data[0])),
    delete: vi.fn(() => of(undefined)),
  };
}

describe('ProjetsComponent', () => {
  let service: ReturnType<typeof createServiceMock>;
  let component: ProjetsComponent;

  beforeEach(async () => {
    service = createServiceMock();
    await TestBed.configureTestingModule({
      imports: [ProjetsComponent],
      providers: [{ provide: ProjetService, useValue: service }],
    }).compileComponents();
    const fixture = TestBed.createComponent(ProjetsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('charge les projets au demarrage', () => {
    expect(component.projets()).toEqual(data);
  });

  it('openAdd prepare un projet vide', () => {
    component.openAdd();
    expect(component.current()).toEqual({ sujet: '' });
  });

  it('save ajoute un nouveau projet', () => {
    component.openAdd();
    component.update('sujet', 'Kubernetes');
    component.save();
    expect(service.add).toHaveBeenCalledWith({ sujet: 'Kubernetes' });
  });
});
