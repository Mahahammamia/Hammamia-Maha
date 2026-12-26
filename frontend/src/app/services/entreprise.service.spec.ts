import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { API_BASE_URL } from '../api.config';
import { EntrepriseService } from './entreprise.service';

describe('EntrepriseService', () => {
  it('utilise la ressource /entreprise', () => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    const service = TestBed.inject(EntrepriseService);
    const httpMock = TestBed.inject(HttpTestingController);

    service.getAll().subscribe(result => expect(result.length).toBe(1));
    httpMock.expectOne(`${API_BASE_URL}/entreprise/all`).flush([{ id: 1, nom: 'Esprit', adresse: 'Tunis' }]);
    httpMock.verify();
  });
});
