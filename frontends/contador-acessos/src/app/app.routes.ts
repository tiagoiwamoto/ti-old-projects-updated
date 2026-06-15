import { Routes } from '@angular/router';
import { ContadorDashboard } from './components/contador-dashboard/contador-dashboard';

export const routes: Routes = [
  { path: '', component: ContadorDashboard },
  { path: '**', redirectTo: '' }
];
