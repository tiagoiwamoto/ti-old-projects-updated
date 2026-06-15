import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ContadorService, ContadorResponse } from '../../services/contador';

@Component({
  selector: 'app-contador-dashboard',
  imports: [CommonModule, FormsModule],
  templateUrl: './contador-dashboard.html',
  styleUrl: './contador-dashboard.css',
})
export class ContadorDashboard implements OnInit {
  contadores: ContadorResponse[] = [];
  pagina: string = '';
  contadorAtual: ContadorResponse | null = null;
  loading: boolean = false;
  error: string = '';

  constructor(
    private contadorService: ContadorService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.carregarTodosContadores();
  }

  carregarTodosContadores(): void {
    this.loading = true;
    this.error = '';

    this.contadorService.listar().subscribe({
      next: (data) => {
        this.contadores = data;
        this.loading = false;
        this.cdr.detectChanges();
      },
      error: (err) => {
        this.error = 'Erro ao carregar contadores. Tente novamente.';
        this.loading = false;
        console.error('Erro:', err);
        this.cdr.detectChanges();
      }
    });
  }

  buscarContador(): void {
    if (!this.pagina) {
      return;
    }

    this.loading = true;
    this.error = '';

    this.contadorService.buscar(this.pagina).subscribe({
      next: (data) => {
        this.contadorAtual = data;
        this.loading = false;
        this.cdr.detectChanges();
      },
      error: (err) => {
        this.error = 'Erro ao buscar contador. Tente novamente.';
        this.loading = false;
        console.error('Erro:', err);
        this.cdr.detectChanges();
      }
    });
  }

  incrementarContador(pagina: string): void {
    this.loading = true;
    this.error = '';

    this.contadorService.incrementar(pagina).subscribe({
      next: (data) => {
        console.log('Contador incrementado:', data);
        this.contadorAtual = data;

        // Atualizar a lista de contadores
        const index = this.contadores.findIndex(c => c.pagina === pagina);
        if (index !== -1) {
          // Criar uma nova referência para forçar a detecção de mudanças
          this.contadores = [
            ...this.contadores.slice(0, index),
            data,
            ...this.contadores.slice(index + 1)
          ];
        } else {
          this.contadores = [...this.contadores, data];
        }

        this.loading = false;
        this.cdr.detectChanges();
        console.log('Lista de contadores atualizada:', this.contadores);
      },
      error: (err) => {
        this.error = 'Erro ao incrementar contador. Tente novamente.';
        this.loading = false;
        console.error('Erro:', err);
        this.cdr.detectChanges();
      }
    });
  }

  selecionarContador(contador: ContadorResponse): void {
    this.contadorAtual = contador;
    this.pagina = contador.pagina;
  }
}
