import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface LivroResponse {
  nome: string;
  mensagem: string;
  email: string;
  pagina: string;
  post: string;
  createdAt: string;
}

export interface LivroRequest {
  nome: string;
  mensagem: string;
  email: string;
  pagina: string;
  post: string;
}

@Injectable({
  providedIn: 'root'
})
export class LivroService {
  private apiUrl = 'http://localhost:8081/livros';

  constructor(private http: HttpClient) {}

  getComentarios(pagina: string, post: string): Observable<LivroResponse[]> {
    const url = `${this.apiUrl}/pagina/${pagina}/post/${post}`;
    console.log('Chamando API:', url);
    return this.http.get<LivroResponse[]>(url);
  }

  criarComentario(request: LivroRequest): Observable<LivroResponse> {
    return this.http.post<LivroResponse>(this.apiUrl, request);
  }
}
