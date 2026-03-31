import { Routes } from '@angular/router';


export const routes: Routes = [
  {
    path: 'home',
    loadComponent: () => import('./pages/home/home.page').then((m) => m.HomePage),
  },
  {
    path: '',
    redirectTo: 'home',
    pathMatch: 'full',
  },
  // Comprar con categorias generales
  { path: 'comprar', 
    loadComponent: () => import('./pages/comprar/comprar.page').then(m => m.ComprarPage) },
  //Página de comprar con subcategorias
  { path: 'comprar/:categoriaId/:categoriaSlug', 
    loadComponent: () => import('./pages/categoria/categoria.page').then(m => m.CategoriaPage) },

  // Página de categoría/subcategoría (URL limpia)
  { path: 'comprar/:categoriaId/:categoriaSlug/:subcategoriaId/:subcategoriaSlug', 
   loadComponent: () => import('./pages/categoria/categoria.page').then(m => m.CategoriaPage) },

  {
    path: 'mis-ventas',
    loadComponent: () => import('./pages/mis-ventas/mis-ventas.page').then( m => m.MisVentasPage)
  },
  {
    path: 'perfil/:id',
    loadComponent: () => import('./pages/perfil/perfil.page').then( m => m.PerfilPage)
  },
  {
    path: 'producto/:id',
    loadComponent: () => import('./pages/producto/producto.page').then( m => m.ProductoPage)
  },
  {
    path: 'crear-producto',
    loadComponent: () => import('./crear-producto/crear-producto.page').then( m => m.CrearProductoPage)
  },
  {
    path: 'bandeja-entrada',
    loadComponent: () => import('./bandeja-entrada/bandeja-entrada.page').then( m => m.BandejaEntradaPage)
  },
  {
    path: 'conversacion',
    loadComponent: () => import('./conversacion/conversacion.page').then( m => m.ConversacionPage)
  },
];
