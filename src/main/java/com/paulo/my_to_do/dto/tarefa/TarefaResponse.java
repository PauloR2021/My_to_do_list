package com.paulo.my_to_do.dto.tarefa;

import com.paulo.my_to_do.enums.EnumStatus;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record TarefaResponse(
        Long id,
        String tarefa,
        String descricao,
        EnumStatus status,
        LocalDate dtInicio,
        LocalDate dtFim,
        LocalDate dtCriacao
) {
}
