import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { API_BASE_URL } from '../api.config';
import { ProjetDetailleService } from './projet-detaille.service';

describe('ProjetDetailleService', () => {
  let service: ProjetDetailleService;
  let httpMock: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    service = TestBed.inject(ProjetDetailleService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => httpMock.verify());

  it('utilise la ressource /projet-detaille', () => {
    service.getAll().subscribe(result => expect(result).toEqual([]));
    httpMock.expectOne(`${API_BASE_URL}/projet-detaille/all`).flush([]);
  });

  it('assignToProjet envoie un PUT sur /assign-projet/{detail}/{projet}', () => {
    service.assignToProjet(2, 3).subscribe(result => expect(result.id).toBe(2));
    const req = httpMock.expectOne(`${API_BASE_URL}/projet-detaille/assign-projet/2/3`);
    expect(req.request.method).toBe('PUT');
    req.flush({ id: 2, description: 'Desc', technologie: 'Docker', coutProvisoire: 10, dateDebut: '2026-12-01' });
  });
});
