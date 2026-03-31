import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { UsuarioDTO } from 'src/app/models/UsuarioDTO';

@Injectable({
  providedIn: 'root',
})
export class UsuarioService {


  //private apiUrl = 'http://192.168.1.140:8080/api/usuarios';
  private apiUrl = 'http://192.168.1.133:8080/api/usuarios';

  constructor(private http: HttpClient) {}

  getUsuario(id: number): Observable<UsuarioDTO> {

    return this.http.get<UsuarioDTO>(`${this.apiUrl}/${id}`);
  }


}
