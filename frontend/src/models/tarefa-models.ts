
export interface TarefaRequest {
  tarefa:string;
  descricao:string;
  status:string;
  dtInicio?: string | null;
  dtFim?: string | null;
}

export interface TarefaResponse {
  id: number;
  tarefa: string;
  descricao: string;
  status: 'PENDENTE' | 'EM_ANDAMENTO' | 'CONCLUIDA';
  dtInicio: string | null;
  dtFim: string | null;
  dtCriacao: string;
}
