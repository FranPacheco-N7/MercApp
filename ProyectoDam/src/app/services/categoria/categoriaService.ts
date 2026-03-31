import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { CategoriaDTO } from 'src/app/models/CategoriaDTO';
import { SubCategoriaDTO } from 'src/app/models/SubCategoriaDTO';
import { UsuarioDestacadoDTO } from 'src/app/models/UsuarioDestacadoDTO';
import { ProductoResumenDTO } from 'src/app/models/ProductoDestacadoDTO';
import { CategoriaDestacadosDTO } from 'src/app/models/CategoriaDestacadosDTO';


@Injectable({
  providedIn: 'root'
})
export class CategoriaService {

 // private apiUrl = 'http://192.168.1.140:8080/api/categorias';

  private apiUrl = 'http://192.168.1.133:8080/api/categorias';

  constructor(private http: HttpClient) {}

  // Listar todas las categorías
  getCategorias(): Observable<CategoriaDTO[]> {
    return this.http.get<CategoriaDTO[]>(this.apiUrl);
  }

  // Listar todas las subcategorias
   getsubCategorias(idCategoria: number): Observable<SubCategoriaDTO[]> {
    return this.http.get<SubCategoriaDTO[]>(`${this.apiUrl}/categoria/${idCategoria}`);
  }

  // Traer perfiles y productos destacados de una categoría
  // Hay que controlar que no se pasen valores de 0 o null
  getDestacados(categoriaId?: number, subcategoriaId?: number): Observable<CategoriaDestacadosDTO> {

    let params: any = {};

    if (categoriaId != null && categoriaId !== 0) params.categoriaId = categoriaId;
    if (subcategoriaId != null && subcategoriaId !== 0) {
    params.subcategoriaId = subcategoriaId;
  }

    return this.http.get<CategoriaDestacadosDTO>(
    `${this.apiUrl}/categoria/destacados`,
    { params }
  );
  }
}
