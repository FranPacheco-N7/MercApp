import { Component, OnInit } from '@angular/core';
import { CommonModule,  } from '@angular/common';
import { IonicModule, MenuController } from '@ionic/angular';
import { FormsModule } from '@angular/forms';
import { IonContent, IonHeader, IonTitle, IonToolbar } from '@ionic/angular/standalone';
import { HeaderComponent } from "src/app/components/header/header.component";

@Component({
  selector: 'app-mis-ventas',
  templateUrl: './mis-ventas.page.html',
  styleUrls: ['./mis-ventas.page.scss'],
  standalone: true,
  imports: [CommonModule, IonicModule, FormsModule, HeaderComponent]
})
export class MisVentasPage implements OnInit {

  constructor() { }

  ngOnInit() {
  }
  
 usuario = { 
    nombre: 'Usuario123', 
    foto: 'assets/perfil.png',
    fechaRegistro: '2023-04-15',
    localidad: 'Madrid',
    productosVendidos: 27,
    notaMedia: 4.3 };
    esPropioUsuario = true;

  productos = [
  {
    id: 1,
    nombre: 'iPhone 13 Pro',
    precio: 750,
    estado: 'en venta',
    foto: 'assets/movil.jpg',
    descripcion: 'iPhone 13 Pro en perfecto estado, siempre con funda y protector.',
    fechaPublicacion: '2026-01-10'
  },
  {
    id: 2,
    nombre: 'Lavadora',
    precio: 450,
    estado: 'vendido',
    foto: 'assets/lavadora.jpg',
    descripcion: 'Lavadora de 50 kgs',
    fechaPublicacion: '2026-01-10'
  }
];

productosFiltrados = [...this.productos];

// filtros
filtroEstado: string = '';
filtroFecha: string | null = null;

aplicarFiltros() {
  this.productosFiltrados = this.productos.filter(producto => {

    const coincideEstado =
      !this.filtroEstado || producto.estado === this.filtroEstado;

    const coincideFecha =
      !this.filtroFecha ||
      new Date(producto.fechaPublicacion) >= new Date(this.filtroFecha);

    return coincideEstado && coincideFecha;
  });
}
}
