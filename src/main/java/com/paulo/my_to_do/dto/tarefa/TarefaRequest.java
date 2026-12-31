package com.paulo.my_to_do.dto.tarefa;

import com.paulo.my_to_do.enums.EnumStatus;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record TarefaRequest(
        @NotBlank(message = "A tarefa é obrigatório")
        @Size(max = 50, message = "A tarefa deve ter até 50 caracteres")
                String tarefa,

        @NotBlank(message = "A descrição é obrigatório")
        String descricao,

        @NotNull(message = "Status é obrigatório")
        EnumStatus status,

        @FutureOrPresent(message = "A data de início não pode estar no passado")
        LocalDate dtInicio,

        @FutureOrPresent(message = "A data de término não pode estar no passado")
        LocalDate dtFim
) {
}
