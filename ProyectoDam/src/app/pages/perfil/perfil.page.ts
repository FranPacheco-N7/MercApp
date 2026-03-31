import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { IonicModule } from '@ionic/angular';
import { ActivatedRoute, RouterModule } from '@angular/router';
import { AuthService } from 'src/app/services/autenticacion/auth-service';

import { addIcons } from 'ionicons';
import { star, starOutline } from 'ionicons/icons';
import { HeaderComponent } from "src/app/components/header/header.component";
import { UsuarioDTO } from 'src/app/models/UsuarioDTO';
import { UsuarioService } from 'src/app/services/usuario/usuarioService';
import { ProductoDTO } from 'src/app/models/ProductoDTO';
import { ProductoService } from 'src/app/services/producto/productoService';
import { ResenaService } from 'src/app/services/resena/resenaService';
import { ResenaDTO } from 'src/app/models/ResenaDTO';

@Component({
  selector: 'app-perfil',
  templateUrl: './perfil.page.html',
  styleUrls: ['./perfil.page.scss'],
  standalone: true,
  imports: [CommonModule, IonicModule, FormsModule, RouterModule, HeaderComponent]
})
export class PerfilPage implements OnInit {



  constructor(
    private route: ActivatedRoute, 
    private usuarioService: UsuarioService, 
    private productoService: ProductoService,
    private resenaService: ResenaService, 
    private authService: AuthService) {

  addIcons({
    star,
    'star-outline': starOutline
  });
}
id!: number;

  ngOnInit() {
    this.route.paramMap.subscribe(params => {
    this.id = Number(params.get('id'));
    //const idUsuarioLogueado = this.authService.getUsuario().id;
    this.cargarPerfil();
    this.cargarUltimosProductos();
    this.cargarUltimasReseñasHechas();
    this.cargarUltimasReseñasRecibidas();

  });
  }

  usuarioBack: UsuarioDTO | undefined;
  cantidadProductos: number | undefined;
  ultimosArticulos: ProductoDTO[] | undefined;
  resenasHechas: ResenaDTO[] | undefined;
  resenasRecibidas: ResenaDTO[] | undefined;
 
  esPropioUsuario: boolean = true;

   cargarPerfil() {
    this.usuarioService.getUsuario(this.id).subscribe(data => {
      console.log("Usuario recibido:", data);
      this.usuarioBack = data;
    })
  }


    cargarUltimosProductos() {

      this.productoService.getUltimosProductosUsuario(this.id).subscribe(data => {
      console.log("Productos recibidos:", data);
      this.ultimosArticulos = data;
    })
    }
     
    cargarUltimasReseñasHechas() {

      this.resenaService.getUltimasResenasHechas(this.id).subscribe(data => {
        console.log("Reseñas hechas:", data)
        this.resenasHechas = data;
      })
    }

    cargarUltimasReseñasRecibidas() {

      this.resenaService.getUltimasResenasRecibidas(this.id).subscribe(data => {
        console.log("Reseñas recibidas:", data)
        this.resenasRecibidas = data;
      })
    }

}
