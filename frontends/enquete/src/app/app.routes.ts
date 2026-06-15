import { Routes } from '@angular/router';
import { EnqueteDashboard } from './components/enquete-dashboard/enquete-dashboard';

export const routes: Routes = [
  { path: '', component: EnqueteDashboard },
  { path: '**', redirectTo: '' }
];
