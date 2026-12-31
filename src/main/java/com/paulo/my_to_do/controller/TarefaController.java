package com.paulo.my_to_do.controller;

import com.paulo.my_to_do.dto.api.ApiResponse;
import com.paulo.my_to_do.dto.tarefa.TarefaRequest;
import com.paulo.my_to_do.dto.tarefa.TarefaResponse;
import com.paulo.my_to_do.service.TarefaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tarefa")
public class TarefaController {

    private final TarefaService tarefaService;

    public TarefaController(TarefaService tarefaService){
        this.tarefaService = tarefaService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TarefaResponse>> novaTarefa(
            @RequestBody @Valid TarefaRequest request
    ){
            TarefaResponse response = tarefaService.criarTarefa(request);

            ApiResponse<TarefaResponse> resposta = ApiResponse.sucesso(
                    "Tarefa cadastrada com sucesso",
                    response
            );

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(resposta);
    }



}
