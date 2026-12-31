package com.paulo.my_to_do.service;

import com.paulo.my_to_do.dto.tarefa.TarefaRequest;
import com.paulo.my_to_do.dto.tarefa.TarefaResponse;
import com.paulo.my_to_do.entity.TarefaEntity;
import com.paulo.my_to_do.enums.EnumStatus;
import com.paulo.my_to_do.execption.DataException;
import com.paulo.my_to_do.repository.TarefaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TarefaService {

    private final TarefaRepository tarefaRepository;

    public TarefaService(TarefaRepository tarefaRepository){
        this.tarefaRepository = tarefaRepository;
    }


    @Transactional
    public TarefaResponse criarTarefa(TarefaRequest request){
        // Validar datas
        if (request.dtInicio() != null && request.dtFim() != null) {
            if (request.dtFim().isBefore(request.dtInicio())) {
                throw new DataException("A data de término não pode ser anterior à data de início");
            }
        }

        TarefaEntity novaTarefa = new TarefaEntity();

        novaTarefa.setTarefa(request.tarefa().trim());
        novaTarefa.setDescricao(request.descricao().trim());
        novaTarefa.setStatus(request.status());
        novaTarefa.setDtInicio(request.dtInicio());
        novaTarefa.setDtFim(request.dtFim());

        TarefaEntity salvarTarefa = tarefaRepository.save(novaTarefa);

        return toResponse(salvarTarefa);
    }

    public List<TarefaResponse> listarTodasTarefas()
    {
        return tarefaRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }


    private TarefaResponse toResponse(TarefaEntity entity){
        return new TarefaResponse(
                entity.getId(),
                entity.getTarefa(),
                entity.getDescricao(),
                entity.getStatus(),
                entity.getDtInicio(),
                entity.getDtFim(),
                entity.getDtCriacao()
        );
    }
}
