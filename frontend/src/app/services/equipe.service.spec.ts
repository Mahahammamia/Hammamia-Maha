import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { API_BASE_URL } from '../api.config';
import { EquipeService } from './equipe.service';

describe('EquipeService', () => {
  let service: EquipeService;
  let httpMock: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    service = TestBed.inject(EquipeService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => httpMock.verify());

  it('utilise la ressource /equipe', () => {
    service.getAll().subscribe(result => expect(result).toEqual([]));
    httpMock.expectOne(`${API_BASE_URL}/equipe/all`).flush([]);
  });

  it('assignToEntreprise envoie un PUT sur /assign-entreprise/{equipe}/{entreprise}', () => {
    service.assignToEntreprise(1, 5).subscribe(result => expect(result.id).toBe(1));
    const req = httpMock.expectOne(`${API_BASE_URL}/equipe/assign-entreprise/1/5`);
    expect(req.request.method).toBe('PUT');
    req.flush({ id: 1, nom: 'Equipe A', specialite: 'Backend' });
  });
});
