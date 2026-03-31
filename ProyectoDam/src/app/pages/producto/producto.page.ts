import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { IonContent, IonHeader, IonTitle, IonToolbar } from '@ionic/angular/standalone';
import { ActivatedRoute, RouterModule } from '@angular/router';
import { IonicModule } from "@ionic/angular";
import { HeaderComponent } from "src/app/components/header/header.component";
import { ProductoService } from 'src/app/services/producto/productoService';
import { ProductoDTO } from 'src/app/models/ProductoDTO';
import { UsuarioService } from 'src/app/services/usuario/usuarioService';
import { UsuarioDTO } from 'src/app/models/UsuarioDTO';
import { idCard } from 'ionicons/icons';

@Component({
  selector: 'app-producto',
  templateUrl: './producto.page.html',
  styleUrls: ['./producto.page.scss'],
  standalone: true,
  imports: [IonicModule, RouterModule, CommonModule, FormsModule, HeaderComponent]
})
export class ProductoPage implements OnInit {

  
   producto: ProductoDTO | undefined;
   usuario: UsuarioDTO | undefined;
 

  constructor(private route: ActivatedRoute, private productoService: ProductoService, private usuarioService: UsuarioService) { }

  id!: number;

  ngOnInit() {

    this.route.paramMap.subscribe(params => {
    this.id = Number(params.get('id'));
   
    this.getProducto();
  });


  }
  

  getProducto(){

    this.productoService.getProducto(this.id).subscribe(data => {
      console.log("Producto recibido: ", data)
      this.producto = data;

          // Ahora que tenemos el producto, podemos usar su usuarioId
    if (this.producto.usuarioId) {
    
     this.usuarioService.getUsuario(this.producto.usuarioId).subscribe(data => {
      console.log("Usuario del producto recibido: ", data)
       
      this.usuario = data;
      console.log('ID recibido en PerfilPage:', this.usuario.id);
    })


  }
    })

 
  }
   
    
}
