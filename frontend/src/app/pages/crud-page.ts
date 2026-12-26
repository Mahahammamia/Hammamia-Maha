import { Directive, OnInit, signal } from '@angular/core';
import { CrudService } from '../services/crud.service';

/** Toute entite geree par une page CRUD possede un identifiant optionnel. */
export interface Identifiable {
  id?: number;
}

/**
 * Logique commune aux 4 pages CRUD (Entreprises, Equipes, Projets, Projets detailles) :
 * chargement, ajout, modification, suppression. Chaque page herite de cette classe
 * au lieu de dupliquer le meme code.
 */
@Directive()
export abstract class CrudPage<T extends Identifiable> implements OnInit {
  protected abstract readonly service: CrudService<T>;
  protected abstract readonly deleteMessage: string;

  /** Objet vide utilise par le formulaire d'ajout. */
  protected abstract emptyItem(): T;

  readonly items = signal<T[]>([]);
  readonly showForm = signal(false);
  readonly editMode = signal(false);
  readonly current = signal<T>({} as T);

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    this.service.getAll().subscribe(data => this.items.set(data));
  }

  openAdd(): void {
    this.current.set(this.emptyItem());
    this.editMode.set(false);
    this.showForm.set(true);
  }

  edit(item: T): void {
    this.current.set({ ...item });
    this.editMode.set(true);
    this.showForm.set(true);
  }

  save(): void {
    const payload = this.toPayload(this.current());
    const request = this.editMode() ? this.service.update(payload) : this.service.add(payload);
    request.subscribe(() => {
      this.load();
      this.cancel();
    });
  }

  delete(id: number): void {
    if (confirm(this.deleteMessage)) {
      this.service.delete(id).subscribe(() => this.load());
    }
  }

  cancel(): void {
    this.showForm.set(false);
  }

  update(field: keyof T, value: string | number): void {
    this.current.update(c => ({ ...c, [field]: value }) as T);
  }

  /** Objet envoye au backend ; les pages avec une relation le completent. */
  protected toPayload(item: T): T {
    return item;
  }
}
