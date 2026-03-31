import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root',
})
export class AuthService {

  private usuario: any = null;

  constructor() {}

  setUsuario(usuario: any) {
    this.usuario = usuario;
  }

  getUsuario() {
    return this.usuario;
  }
}
