import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { IonContent, IonHeader, IonTitle, IonToolbar } from '@ionic/angular/standalone';
import { IonicModule } from "@ionic/angular";
import { addIcons } from 'ionicons';
import { searchOutline } from 'ionicons/icons';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { HeaderComponent } from "src/app/components/header/header.component";
import { CategoriaService } from 'src/app/services/categoria/categoriaService'
import { CategoriaDTO} from 'src/app/models/CategoriaDTO';
import { SubCategoriaDTO } from 'src/app/models/SubCategoriaDTO';

@Component({
  selector: 'app-comprar',
  templateUrl: './comprar.page.html',
  styleUrls: ['./comprar.page.scss'],
  standalone: true,
  imports: [IonicModule, CommonModule, FormsModule, HeaderComponent]
})
export class ComprarPage implements OnInit {

  categoriaActual?: string;
  categoriaId?: number;
  subcategoriaActual?: string;

  categorias: CategoriaDTO[] = [];
  subCategorias: SubCategoriaDTO[] = [];
  subcategoriaActiva: any[] = []; // inicializado vacío
  categoriaNombre = '';

  
   busqueda = '';

   constructor(private router: Router, private route: ActivatedRoute, private categoriaService: CategoriaService) {
    addIcons({
      'search-outline': searchOutline
    });
  }

  
  ngOnInit() {

     // this.cargarCategorias();


      this.route.paramMap.subscribe(params => {
      this.categoriaActual = params.get('categoriaSlug') ?? undefined;
      this.categoriaId = Number(params.get('categoriaId') ?? undefined);
      this.subcategoriaActual = params.get('subcategoriaSlug') ?? undefined;

      this.cargarCategorias();
    
  });

  }

 
  cargarCategorias() {

    if(!this.categoriaActual) {

      this.categoriaService.getCategorias().subscribe(data => {
         console.log("Categorías recibidas:", data); // <-- aquí ves el contenido
      this.categorias = data; })

    } else {

      this.categoriaService.getsubCategorias(this.categoriaId!).subscribe(data => {
        console.log("Subcategorías recibidas:", data);
        this.subCategorias = data; })
      

    }
   
   
  }

irACategoria(cat: CategoriaDTO) {
  this.router.navigate(['/comprar', cat.id_categoria, cat.nombre]);
}

irASubcategoria(sub: SubCategoriaDTO) {
  this.router.navigate(['/comprar',
    this.categoriaId,
    this.categoriaActual,
    sub.id_subcategoria,
    sub.nombre
  ]);
}


}
