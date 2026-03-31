import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { ResenaDTO } from 'src/app/models/ResenaDTO';

@Injectable({
  providedIn: 'root',
})
export class ResenaService {

//private apiUrl = 'http://192.168.1.140:8080/api/resenas';
private apiUrl = 'http://192.168.1.133:8080/api/resenas';

constructor(private http: HttpClient) {}

getUltimasResenasGeneral(): Observable<ResenaDTO[]> {

  return this.http.get<ResenaDTO[]>(`${this.apiUrl}/ultimas`);
}

getUltimasResenasHechas(id: number): Observable<ResenaDTO[]> {

  return this.http.get<ResenaDTO[]>(`${this.apiUrl}/usuario/${id}/ultimas5`);
}

getUltimasResenasRecibidas(id: number): Observable<ResenaDTO[]> {

  return this.http.get<ResenaDTO[]>(`${this.apiUrl}/usuario/${id}/resenas-recibidas/ultimas5`);
}

}
