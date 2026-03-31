import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { IonContent, IonHeader, IonTitle, IonToolbar } from '@ionic/angular/standalone';
import { IonicModule } from "@ionic/angular";
import { ActivatedRoute } from '@angular/router';
import { menu, searchOutline } from 'ionicons/icons';
import { addIcons } from 'ionicons';
import { HeaderComponent } from "src/app/components/header/header.component";
import { CategoriaService} from 'src/app/services/categoria/categoriaService';
import { UsuarioDestacadoDTO } from 'src/app/models/UsuarioDestacadoDTO';
import { ProductoResumenDTO } from 'src/app/models/ProductoDestacadoDTO';
import { CategoriaDestacadosDTO } from 'src/app/models/CategoriaDestacadosDTO';
import { ProductoDTO } from 'src/app/models/ProductoDTO';
import { ProductoService } from 'src/app/services/producto/productoService';
import { debounceTime, min, Subject } from 'rxjs';
import { SubCategoriaDTO } from 'src/app/models/SubCategoriaDTO';

@Component({
  selector: 'app-categoria',
  templateUrl: './categoria.page.html',
  styleUrls: ['./categoria.page.scss'],
  standalone: true,
  imports: [IonicModule, CommonModule, FormsModule, RouterLink, HeaderComponent]
})
export class CategoriaPage implements OnInit {


  menuActivo = false;

  categoriaNombre: string = '';
  subcategoriaNombre: string | null = null;
  categoriaId: number | null = null;
  subcategoriaId: number | null = null;

  subCategorias: SubCategoriaDTO[] = [];
  busqueda: string = '';
  minValor: number | null = null;
  maxValor: number | null = null;

  orden?: string | null = null;

  busquedaChanged = new Subject<{
  texto: string;
  min?: number;
  max?: number;
  categoriaId?: number;
}>();

  filtroPrecio: string = ''; // "rango", "alto", "bajo"

  productosFiltrados: ProductoDTO[] = [];

  perfilesDestacados: UsuarioDestacadoDTO[] = [];
  productosDestacados: ProductoResumenDTO[] = [];
  ultimosProductos: ProductoResumenDTO[] = [];

  minChanged = new Subject<number>();
  maxChanged = new Subject<number>();


  showSearchBar = false;
  userTouched = false;
  

  onScroll(event: any) {
    const scrollTop = event.detail.scrollTop;
  
    // aparece después de 50px de scroll o si la barra tiene escrito algo
   this.showSearchBar = scrollTop > 50 || this.busqueda?.trim() !== '' ; 
    
    
  }

  onTouch() {
   this.showSearchBar = !this.showSearchBar;

  }

  //Esto evita que el onTouch se aplique sobre la barra, así no desaparece al pulsarla
  onSearchBarTouch(event: Event) {
  event.stopPropagation();
}
  

  constructor(private route: ActivatedRoute, private router: Router, private categoriaService: CategoriaService, private productoService: ProductoService) {
    addIcons({ 'search-outline': searchOutline });
  }



  ngOnInit() {

    this.categoriaNombre = this.route.snapshot.paramMap.get('categoriaSlug')!;
    this.subcategoriaNombre = this.route.snapshot.paramMap.get('subcategoriaSlug'!); 
    //Estos dos valores si no existen se quedan como null, y null pasa a ser 0 
    // (lo controlo en el servicio, pero se podría manejar directamente desde aquí)
    this.subcategoriaId = Number(this.route.snapshot.paramMap.get('subcategoriaId'));
    this.categoriaId = Number(this.route.snapshot.paramMap.get('categoriaId'))


    this.cargarSubcategorias();
    this.getDestacados();

    
    this.busquedaChanged
    .pipe(debounceTime(500))
    .subscribe(filtros => { //filtros es el nombre que se le pone a lo que se recibe mediante busquedaChanged.next
      this.buscar(filtros);
    });

    this.getUltimos();
    
 
  }

 cargarSubcategorias() {
    this.categoriaService.getsubCategorias(this.categoriaId!).subscribe(data => {
        console.log("Subcategorías recibidas:", data);
        this.subCategorias = data; })
  }     
  
  
  getDestacados() {
    this.categoriaService.getDestacados(
      this.categoriaId ?? undefined, 
      this.subcategoriaId ?? undefined).subscribe({
      next: (res: CategoriaDestacadosDTO) => {
        this.perfilesDestacados = res.perfilesDestacados;
        this.productosDestacados = res.productosDestacados;

         console.log('Perfiles Destacados:', this.perfilesDestacados);
    console.log('Productos Destacados:', this.productosDestacados);
      },
      error: (err) => {
        console.error('Error al cargar la categoría:', err);
      }
    });
  }
  
  getUltimos() {

    this.productoService.getUltimosProductosCategoria(this.categoriaId ?? undefined, 
      this.subcategoriaId ?? undefined).subscribe(data => {
      this.ultimosProductos = data;
    })
  }

  


// Metodos para detectar los cambios en el recuadro min y max del filtro de rango 
// y en el propio cuadro de busqueda.
// Cada vez que se introduce algo se actualiza el Subject y se realiza la llamada
onBusquedaChange(valor: string) {

  this.busquedaChanged.next({ //cada vez que se realiza un .next, se actualiza aquello que tiene un .subscribe y 
                              //realiza lo que se le indique, en este caso this.buscar(filtros)
    texto: valor,
    min: this.minValor ?? undefined,
    max: this.maxValor ?? undefined
  });

}

onMinChange(event: any) {
  this.minValor = Number(event.detail.value);

  this.busquedaChanged.next({ 
    texto: this.busqueda,
    min: this.minValor ?? undefined,
    max: this.maxValor ?? undefined
  });
}

onMaxChange(event: any) {
  this.maxValor = Number(event.detail.value);

  this.busquedaChanged.next({
    texto: this.busqueda,
    min: this.minValor ?? undefined,
    max: this.maxValor ?? undefined
  });
}


ordenar(orden?: string) {
  this.orden = orden;

  this.busquedaChanged.next({
    texto: this.busqueda,
    min: this.minValor ?? undefined,
    max: this.maxValor ?? undefined
  });
}

 buscar(filtros: { texto: string; min?: number; max?: number, categoriaId?: number, subcategoriaId?: number, orden?: string }) {
  this.productoService.busquedaFiltros(
    filtros.texto,
    filtros.min,
    filtros.max,
    this.categoriaId ?? undefined, 
    this.subcategoriaId ?? undefined,
    this.orden ?? undefined

    
  ).subscribe(data => {
    this.productosFiltrados = data;
    console.log("VALOR DE ORDEN:", this.orden)
  });

  console.log("Id categoria:", this.categoriaId, " Id subcategoria: ", this.subcategoriaId)
}

 toggleFiltroMenu() {
  this.menuActivo = !this.menuActivo;
}



filtros = {
  mayor: false,
  menor: false,
  rango: false
};

// Metodo para marcar rango, mayor y menor

toggleFiltro(nombre: 'mayor' | 'menor' | 'rango') {

  // Caso especial: mayor / menor no pueden coexistir
  if (nombre === 'mayor') {
  this.filtros.mayor = !this.filtros.mayor;
  if (this.filtros.mayor) {
    this.filtros.menor = false;
    this.ordenar("desc");
  } else {
    this.ordenar(undefined); // quitar orden si lo desactivas
  }
}

  else if (nombre === 'menor') {
    this.filtros.menor = !this.filtros.menor;
    if (this.filtros.menor) {
      this.filtros.mayor = false;
    this.ordenar("asc")
    } else  {
      this.ordenar(undefined);
    }
  }

  // Rango independiente
  else if (nombre === 'rango') {
    this.filtros.rango = !this.filtros.rango;

    // opcional: limpiar valores si lo desactivas
    if (!this.filtros.rango) {
      this.minValor = null;
      this.maxValor = null;
    }
  }

  console.log('Filtros:', this.filtros);
}



// Comprobador para que se cumpla la lógica de mínimo y máximo
updateRange(min?: number, max?: number) {

  if (min != null) this.minValor = min;
  if (max != null) this.maxValor = max;

  if (this.minValor != null && this.maxValor != null ) {

    if (this.minValor > this.maxValor) {
      console.log("Rango inválido: min no puede ser mayor que max");

      return;
    }
  }

 console.log("Rango min:", this.minValor, "Rango max:", this.maxValor);
}

//Metodo para que no se pueda meter mas caracteres 
// (quizás hay forma de optimizarlo con una lista o metodo ya existente)
blockInvalidKeys(event: KeyboardEvent) {
  if (event.key === '-' || event.key === '+' || event.key === 'e' ||  event.key === ',' ||  event.key === '.') {
    event.preventDefault();
  }
}

irASubcategoria(sub: SubCategoriaDTO) {
  this.router.navigate(['/comprar',
    this.categoriaId,
    this.categoriaNombre,
    sub.id_subcategoria,
    sub.nombre
  ]);



}

}