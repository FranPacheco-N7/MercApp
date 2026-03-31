import { Component } from '@angular/core';
import { IonicModule, MenuController } from '@ionic/angular';
import { RouterLink, RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';
import { addIcons } from 'ionicons';
import { chatbubbleOutline, personOutline, cartOutline, pricetagOutline } from 'ionicons/icons';
import { HeaderComponent } from "src/app/components/header/header.component";
import { ResenaDTO } from 'src/app/models/ResenaDTO';
import { ResenaService } from 'src/app/services/resena/resenaService';



@Component({
  selector: 'app-home',
  templateUrl: 'home.page.html',
  styleUrls: ['home.page.scss'],
  standalone: true,
  imports: [CommonModule, IonicModule, RouterLink, RouterModule, HeaderComponent],
})


export class HomePage {

  constructor(private menu: MenuController, private resenaService: ResenaService) {

      addIcons({
      'chatbubble-outline': chatbubbleOutline,
      'person-outline': personOutline,
      'cart-outline': cartOutline,
      'pricetag-outline': pricetagOutline
    });
  }

  idUsuario = 1;
  ngOnInit() {
    this.menu.close(); // Cierra el menú al cargar la página para que no bloquee clicks
    this.getUltimasResenas();
  }
  
 resenasRecibidas: ResenaDTO[] | undefined;


  
getUltimasResenas() {

  this.resenaService.getUltimasResenasGeneral().subscribe(data => {
  this.resenasRecibidas = data;
 })
}
 
}