import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { IonicModule } from "@ionic/angular";
import { NavController } from '@ionic/angular';
import { RouterModule } from '@angular/router';
import { HeaderComponent } from "../components/header/header.component";

@Component({
  selector: 'app-bandeja-entrada',
  templateUrl: './bandeja-entrada.page.html',
  styleUrls: ['./bandeja-entrada.page.scss'],
  standalone: true,
  imports: [CommonModule, FormsModule, IonicModule, RouterModule, HeaderComponent]
})
export class BandejaEntradaPage implements OnInit {

  constructor(private navCtrl: NavController) {}

  goToChat() {
  this.navCtrl.navigateForward('/conversacion');
  }

  ngOnInit() {
  }

}
