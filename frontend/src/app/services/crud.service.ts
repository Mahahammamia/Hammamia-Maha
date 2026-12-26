import { inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { API_BASE_URL } from '../api.config';

/**
 * Service generique CRUD : les 4 services de l'application heritent de cette classe
 * au lieu de repeter les memes 5 appels HTTP (moins de duplication de code).
 */
export abstract class CrudService<T> {
  protected readonly http = inject(HttpClient);

  /** Chemin de la ressource cote backend, par exemple "projet". */
  protected abstract readonly resource: string;

  protected get api(): string {
    return `${API_BASE_URL}/${this.resource}`;
  }

  getAll(): Observable<T[]> {
    return this.http.get<T[]>(`${this.api}/all`);
  }

  getById(id: number): Observable<T> {
    return this.http.get<T>(`${this.api}/get/${id}`);
  }

  add(item: T): Observable<T> {
    return this.http.post<T>(`${this.api}/add`, item);
  }

  update(item: T): Observable<T> {
    return this.http.put<T>(`${this.api}/update`, item);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.api}/delete/${id}`);
  }
}
