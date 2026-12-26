import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { API_BASE_URL } from '../api.config';
import { Projet } from '../models/projet.model';
import { ProjetService } from './projet.service';

describe('CrudService (teste via ProjetService)', () => {
  const url = `${API_BASE_URL}/projet`;
  const projet: Projet = { id: 1, sujet: 'DevOps' };
  let service: ProjetService;
  let httpMock: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    service = TestBed.inject(ProjetService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => httpMock.verify());

  it('getAll envoie un GET sur /all', () => {
    service.getAll().subscribe(result => expect(result).toEqual([projet]));
    const req = httpMock.expectOne(`${url}/all`);
    expect(req.request.method).toBe('GET');
    req.flush([projet]);
  });

  it('getById envoie un GET sur /get/{id}', () => {
    service.getById(1).subscribe(result => expect(result).toEqual(projet));
    const req = httpMock.expectOne(`${url}/get/1`);
    expect(req.request.method).toBe('GET');
    req.flush(projet);
  });

  it('add envoie un POST avec l objet', () => {
    service.add(projet).subscribe(result => expect(result).toEqual(projet));
    const req = httpMock.expectOne(`${url}/add`);
    expect(req.request.method).toBe('POST');
    expect(req.request.body).toEqual(projet);
    req.flush(projet);
  });

  it('update envoie un PUT avec l objet', () => {
    service.update(projet).subscribe(result => expect(result).toEqual(projet));
    const req = httpMock.expectOne(`${url}/update`);
    expect(req.request.method).toBe('PUT');
    expect(req.request.body).toEqual(projet);
    req.flush(projet);
  });

  it('delete envoie un DELETE sur /delete/{id}', () => {
    service.delete(1).subscribe();
    const req = httpMock.expectOne(`${url}/delete/1`);
    expect(req.request.method).toBe('DELETE');
    req.flush(null);
  });
});
