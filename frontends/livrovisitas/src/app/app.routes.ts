import { Routes } from '@angular/router';
import { LivroLista } from './components/livro-lista/livro-lista';
import { LivroCriar } from './components/livro-criar/livro-criar';

export const routes: Routes = [
  { path: '', component: LivroLista },
  { path: 'criar', component: LivroCriar },
  { path: '**', redirectTo: '' }
];
