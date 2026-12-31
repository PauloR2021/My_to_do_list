import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import {
  TarefaRequest,
  TarefaResponse
} from '../models/tarefa-models';

import { ApiResponse } from '../models/api-response.model';

@Injectable({
  providedIn: 'root'
})
export class TarefaService {

  private readonly apiUrl = 'http://localhost:8080/api/tarefas';

  constructor(private http: HttpClient) {}

  listarTarefas(): Observable<ApiResponse<TarefaResponse[]>> {
    return this.http.get<ApiResponse<TarefaResponse[]>>(this.apiUrl);
  }

  cadastrarTarefa(tarefa: TarefaRequest): Observable<ApiResponse<TarefaResponse>> {
    return this.http.post<ApiResponse<TarefaResponse>>(this.apiUrl, tarefa);
  }
}
