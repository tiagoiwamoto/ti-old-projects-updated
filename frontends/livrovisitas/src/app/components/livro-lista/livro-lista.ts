import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, ActivatedRoute } from '@angular/router';
import { LivroService, LivroResponse } from '../../services/livro';

@Component({
  selector: 'app-livro-lista',
  imports: [CommonModule, FormsModule],
  templateUrl: './livro-lista.html',
  styleUrl: './livro-lista.css',
})
export class LivroLista implements OnInit {
  comentarios: LivroResponse[] = [];
  pagina: string = '';
  post: string = '';
  loading: boolean = false;
  error: string = '';

  constructor(
    private livroService: LivroService,
    private router: Router,
    private route: ActivatedRoute,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    // Verificar se há parâmetros na URL
    this.route.queryParams.subscribe(params => {
      if (params['pagina'] && params['post']) {
        this.pagina = params['pagina'];
        this.post = params['post'];
        this.carregarComentarios();
      }
    });
  }

  carregarComentarios(): void {
    try {
      console.log('=== Iniciando carregarComentarios ===');
      console.log('pagina:', this.pagina, 'post:', this.post);
      
      if (!this.pagina || !this.post) {
        console.log('Parâmetros ausentes - pagina:', this.pagina, 'post:', this.post);
        this.error = 'Por favor, preencha os campos página e post.';
        return;
      }

      console.log('Carregando comentários para pagina:', this.pagina, 'post:', this.post);
      this.loading = true;
      this.error = '';
      this.comentarios = [];
      
      this.livroService.getComentarios(this.pagina, this.post).subscribe({
        next: (data) => {
          console.log('Dados recebidos:', data);
          console.log('Tipo dos dados:', typeof data);
          console.log('É array?', Array.isArray(data));
          console.log('Length dos dados:', Array.isArray(data) ? data.length : 'N/A');
          
          if (Array.isArray(data)) {
            this.comentarios = data;
            console.log('Comentários atribuídos:', this.comentarios);
          } else {
            console.error('Dados não são um array:', data);
            this.error = 'Formato de dados inválido recebido do servidor.';
          }
          
          this.loading = false;
          this.cdr.detectChanges();
        },
        error: (err) => {
          console.error('Erro ao carregar comentários:', err);
          this.error = 'Erro ao carregar comentários. Tente novamente.';
          this.loading = false;
          this.cdr.detectChanges();
        },
        complete: () => {
          console.log('Observable completado');
          this.loading = false;
          this.cdr.detectChanges();
        }
      });
    } catch (error) {
      console.error('Exceção em carregarComentarios:', error);
      this.error = 'Erro inesperado. Tente novamente.';
      this.loading = false;
      this.cdr.detectChanges();
    }
  }

  irParaCriar(): void {
    // Manter os valores atuais de página e post se existirem
    this.router.navigate(['/criar']);
  }

  criarComentarioRapido(): void {
    this.router.navigate(['/criar'], {
      queryParams: { pagina: this.pagina, post: this.post }
    });
  }
}
