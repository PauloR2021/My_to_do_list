import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { FormsModule } from '@angular/forms';


import { TarefaRequest } from '../../../models/tarefa-models';
import { TarefaResponse } from '../../../models/tarefa-models';

import { Footer } from '../components/footer/footer';
import { TarefaService } from '../../../service/tarefa.service';

@Component({
  imports: [Footer, FormsModule],
  selector: 'app-home',
  standalone: true,
  styleUrl: './home.css',
  templateUrl: './home.html',
})

export class Home implements OnInit {

  carregando = false;
  modalAberto = false;

  statusSelecionado: 'PENDENTE' | 'EM_ANDAMENTO' | 'CONCLUIDA' = 'PENDENTE';

  tarefas: TarefaResponse[] = [];

  carregandoTarefas = false;
  erroCarregamento = '';

  novaTarefa: TarefaRequest = {
    tarefa: '',
    descricao: '',
    status: 'PENDENTE',
    dtInicio: null,
    dtFim: null
  }

  constructor(private tarefaService: TarefaService, private cdr: ChangeDetectorRef) { }

  //*Chamando o método que vai chamar as tarefas no banco de dados, ele abre quando o site abre

  ngOnInit(): void {
    this.carregarTarefas();
  }


  //*Método para chamar a API - GET para buscar todas as tarefas cadastradas

  carregarTarefas(): void {
    this.carregandoTarefas = true;
    this.erroCarregamento = '';

    this.tarefaService.listarTarefas().subscribe({

      next: (response) => {

        if (response.sucesso && Array.isArray(response.dados)) {

          this.tarefas = response.dados;
        } else {
          this.erroCarregamento = response.mensagem;
        }

        this.carregandoTarefas = false;

        // Solicita uma nova verificação da tela
        this.cdr.markForCheck();
      },

      error: (erro) => {
        console.error('Erro ao buscar tarefas:', erro);

        this.erroCarregamento = 'Não foi possível carregar as tarefas.';
        this.carregandoTarefas = false;

        this.cdr.markForCheck();
      }
    });
  }


  //*Método para filtar as tarefas por Status
  get tarefasPendentes(): TarefaResponse[] {
    return this.tarefas.filter(
      tarefa => tarefa.status == 'PENDENTE'
    );
  }

  get tarefasEmAndamento(): TarefaResponse[] {
    return this.tarefas.filter(
      tarefa => tarefa.status == 'EM_ANDAMENTO'
    );
  }

  get tarefasConcluidas(): TarefaResponse[] {
    return this.tarefas.filter(
      tarefa => tarefa.status == 'CONCLUIDA'
    );
  }


  //*Método para Abrir o Formulário de Criar Tarefas em Cada Botão de Criar Tarefa
  abrirModal(status: 'PENDENTE' | 'EM_ANDAMENTO' | 'CONCLUIDA'): void {

    this.limparFomulario();

    this.statusSelecionado = status;
    this.novaTarefa.status = status;

    this.modalAberto = true;

  }


  //*Método para Fechar o Formulário de Criar Tarefas
  fecharModal(): void {
    this.modalAberto = false;
    this.limparFomulario();
  }



  //*Método para chamar a API - POST para salvar as tarefas criadas
  criarTarefa(): void {
    this.carregando = true;

    this.tarefaService.cadastrarTarefa(this.novaTarefa).subscribe({

      next: (response) => {

        if (response.sucesso) {

          this.fecharModal();
          this.carregarTarefas();

          alert(response.mensagem);

        } else {
          alert(response.mensagem);
        }

        this.carregando = false;
      },

      error: (erro) => {
        console.error('Erro na API:', erro);

        alert(
          erro.error?.mensagem ||
          'Não foi possível cadastrar a tarefa.'
        );

        this.carregando = false;
      }
    });
  }


  //*Método para Limpar os Formulários
  private limparFomulario(): void {
    this.novaTarefa = {
      tarefa: '',
      descricao: '',
      status: 'PENDENTE',
      dtInicio: null,
      dtFim: null
    };
  }
}
