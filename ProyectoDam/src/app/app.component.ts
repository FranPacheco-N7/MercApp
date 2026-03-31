import { Component } from '@angular/core';
import { IonApp, IonRouterOutlet } from '@ionic/angular/standalone';
import { addIcons } from 'ionicons';
import { homeOutline, cartOutline, pricetagOutline, personOutline, logOutOutline } from 'ionicons/icons';
import { HeaderComponent } from './components/header/header.component';
import { IonicModule } from '@ionic/angular';
import { NavigationEnd, Router, RouterLink, RouterModule } from '@angular/router';

import { filter } from 'rxjs/operators';
import { CommonModule } from '@angular/common';

addIcons({
  'home-outline': homeOutline,
  'cart-outline': cartOutline,
  'pricetag-outline': pricetagOutline,
  'person-outline': personOutline,
  'log-out-outline': logOutOutline
});

@Component({
  selector: 'app-root',
  templateUrl: 'app.component.html',
  imports: [ CommonModule, IonicModule, IonicModule, RouterLink, RouterModule],
})
export class AppComponent {

   showFab = true;

  constructor(public router: Router) {

    

  
}}
