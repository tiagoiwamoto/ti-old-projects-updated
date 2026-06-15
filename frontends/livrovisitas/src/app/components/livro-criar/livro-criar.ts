import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { LivroService, LivroRequest } from '../../services/livro';

@Component({
  selector: 'app-livro-criar',
  imports: [CommonModule, FormsModule],
  templateUrl: './livro-criar.html',
  styleUrl: './livro-criar.css',
})
export class LivroCriar {
  nome: string = '';
  mensagem: string = '';
  email: string = '';
  pagina: string = '';
  post: string = '';
  
  loading: boolean = false;
  error: string = '';
  sucesso: boolean = false;

  constructor(
    private livroService: LivroService,
    private router: Router
  ) {}

  criarComentario(): void {
    if (!this.nome || !this.mensagem || !this.email || !this.pagina || !this.post) {
      this.error = 'Todos os campos são obrigatórios.';
      return;
    }

    // Validação simples de email
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!emailRegex.test(this.email)) {
      this.error = 'Por favor, insira um email válido.';
      return;
    }

    const request: LivroRequest = {
      nome: this.nome,
      mensagem: this.mensagem,
      email: this.email,
      pagina: this.pagina,
      post: this.post
    };

    this.loading = true;
    this.error = '';
    this.sucesso = false;

    this.livroService.criarComentario(request).subscribe({
      next: (response) => {
        this.loading = false;
        this.sucesso = true;
        // Limpar o formulário após 2 segundos e redirecionar
        setTimeout(() => {
          this.limparFormulario();
          this.router.navigate(['/'], {
            queryParams: { pagina: this.pagina, post: this.post }
          });
        }, 2000);
      },
      error: (err) => {
        this.error = 'Erro ao criar comentário. Tente novamente.';
        this.loading = false;
        console.error('Erro:', err);
      }
    });
  }

  limparFormulario(): void {
    this.nome = '';
    this.mensagem = '';
    this.email = '';
    this.pagina = '';
    this.post = '';
    this.error = '';
    this.sucesso = false;
  }

  voltar(): void {
    this.router.navigate(['/']);
  }
}
