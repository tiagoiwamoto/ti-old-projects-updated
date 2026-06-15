import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { EnqueteService, EnqueteResponse, EnqueteRequest } from '../../services/enquete';

@Component({
  selector: 'app-enquete-dashboard',
  imports: [CommonModule, FormsModule],
  templateUrl: './enquete-dashboard.html',
  styleUrl: './enquete-dashboard.css',
})
export class EnqueteDashboard implements OnInit {
  enquetes: EnqueteResponse[] = [];
  enqueteSelecionada: EnqueteResponse | null = null;
  loading: boolean = false;
  error: string = '';
  
  // Formulário de criação
  novaPergunta: string = '';
  novasOpcoes: string = '';
  showForm: boolean = false;

  constructor(
    private enqueteService: EnqueteService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.carregarEnquetesAtivas();
  }

  carregarEnquetesAtivas(): void {
    this.loading = true;
    this.error = '';

    this.enqueteService.listarAtivas().subscribe({
      next: (data) => {
        this.enquetes = data;
        this.loading = false;
        this.cdr.detectChanges();
      },
      error: (err) => {
        this.error = 'Erro ao carregar enquetes. Tente novamente.';
        this.loading = false;
        console.error('Erro:', err);
        this.cdr.detectChanges();
      }
    });
  }

  selecionarEnquete(enquete: EnqueteResponse): void {
    this.enqueteSelecionada = enquete;
  }

  votar(opcaoId: number): void {
    if (!this.enqueteSelecionada) {
      return;
    }

    this.loading = true;
    this.error = '';

    this.enqueteService.votar(this.enqueteSelecionada.id, opcaoId).subscribe({
      next: (data) => {
        console.log('Voto registrado com sucesso:', data);
        this.enqueteSelecionada = data;

        // Atualizar a lista de enquetes com nova referência
        const index = this.enquetes.findIndex(e => e.id === data.id);
        if (index !== -1) {
          this.enquetes = [
            ...this.enquetes.slice(0, index),
            data,
            ...this.enquetes.slice(index + 1)
          ];
        }

        this.loading = false;
        this.cdr.detectChanges();
        console.log('Lista de enquetes atualizada após voto');
      },
      error: (err) => {
        this.error = 'Erro ao votar. Tente novamente.';
        this.loading = false;
        console.error('Erro:', err);
        this.cdr.detectChanges();
      }
    });
  }

  desativarEnquete(id: number): void {
    this.loading = true;
    this.error = '';

    this.enqueteService.desativar(id).subscribe({
      next: (data) => {
        console.log('Enquete desativada:', data);
        // Remover da lista de enquetes ativas
        this.enquetes = this.enquetes.filter(e => e.id !== id);
        if (this.enqueteSelecionada && this.enqueteSelecionada.id === id) {
          this.enqueteSelecionada = null;
        }
        this.loading = false;
        this.cdr.detectChanges();
        console.log('Lista de enquetes atualizada após desativar');
      },
      error: (err) => {
        this.error = 'Erro ao desativar enquete. Tente novamente.';
        this.loading = false;
        console.error('Erro:', err);
        this.cdr.detectChanges();
      }
    });
  }

  criarEnquete(): void {
    if (!this.novaPergunta || !this.novasOpcoes) {
      this.error = 'Preencha todos os campos.';
      return;
    }

    const opcoesArray = this.novasOpcoes.split(',').map(op => op.trim()).filter(op => op);
    if (opcoesArray.length < 2) {
      this.error = 'Adicione pelo menos 2 opções separadas por vírgula.';
      return;
    }

    const request: EnqueteRequest = {
      pergunta: this.novaPergunta,
      opcoes: opcoesArray
    };

    this.loading = true;
    this.error = '';

    this.enqueteService.criar(request).subscribe({
      next: (data) => {
        console.log('Enquete criada com sucesso:', data);
        // Criar nova referência do array para forçar detecção de mudanças
        this.enquetes = [...this.enquetes, data];
        this.novaPergunta = '';
        this.novasOpcoes = '';
        this.showForm = false;
        this.loading = false;
        this.cdr.detectChanges();
        console.log('Lista de enquetes atualizada após criação');
      },
      error: (err) => {
        this.error = 'Erro ao criar enquete. Tente novamente.';
        this.loading = false;
        console.error('Erro:', err);
        this.cdr.detectChanges();
      }
    });
  }

  toggleForm(): void {
    this.showForm = !this.showForm;
    this.error = '';
    this.cdr.detectChanges();
  }

  calcularPorcentagem(votos: number): number {
    if (!this.enqueteSelecionada) {
      return 0;
    }
    const total = this.enqueteSelecionada.opcoes.reduce((sum, op) => sum + op.votos, 0);
    return total > 0 ? (votos / total) * 100 : 0;
  }

  getTotalVotos(): number {
    if (!this.enqueteSelecionada) {
      return 0;
    }
    return this.enqueteSelecionada.opcoes.reduce((sum, op) => sum + op.votos, 0);
  }
}
