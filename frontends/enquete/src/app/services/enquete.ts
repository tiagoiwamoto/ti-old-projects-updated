import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface OpcaoEnqueteResponse {
  id: number;
  descricao: string;
  votos: number;
}

export interface EnqueteResponse {
  id: number;
  pergunta: string;
  ativa: boolean;
  createdAt: string;
  updatedAt: string;
  opcoes: OpcaoEnqueteResponse[];
}

export interface EnqueteRequest {
  pergunta: string;
  opcoes: string[];
}

@Injectable({
  providedIn: 'root'
})
export class EnqueteService {
  private apiUrl = 'http://localhost:8083/enquetes';

  constructor(private http: HttpClient) {}

  criar(request: EnqueteRequest): Observable<EnqueteResponse> {
    return this.http.post<EnqueteResponse>(this.apiUrl, request);
  }

  buscar(id: number): Observable<EnqueteResponse> {
    return this.http.get<EnqueteResponse>(`${this.apiUrl}/${id}`);
  }

  listarAtivas(): Observable<EnqueteResponse[]> {
    return this.http.get<EnqueteResponse[]>(`${this.apiUrl}/ativas`);
  }

  votar(enqueteId: number, opcaoId: number): Observable<EnqueteResponse> {
    return this.http.post<EnqueteResponse>(`${this.apiUrl}/${enqueteId}/votar/${opcaoId}`, {});
  }

  desativar(id: number): Observable<EnqueteResponse> {
    return this.http.post<EnqueteResponse>(`${this.apiUrl}/${id}/desativar`, {});
  }
}
