import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface ContadorResponse {
  pagina: string;
  contador: number;
  createdAt: string;
  updatedAt: string;
}

@Injectable({
  providedIn: 'root'
})
export class ContadorService {
  private apiUrl = 'http://localhost:8082/contador-acessos';

  constructor(private http: HttpClient) {}

  incrementar(pagina: string): Observable<ContadorResponse> {
    return this.http.post<ContadorResponse>(`${this.apiUrl}/incrementar/${pagina}`, {});
  }

  buscar(pagina: string): Observable<ContadorResponse> {
    return this.http.get<ContadorResponse>(`${this.apiUrl}/buscar/${pagina}`);
  }

  listar(): Observable<ContadorResponse[]> {
    return this.http.get<ContadorResponse[]>(`${this.apiUrl}/listar`);
  }
}
