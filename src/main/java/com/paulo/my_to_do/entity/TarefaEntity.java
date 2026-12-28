package com.paulo.my_to_do.entity;

import com.ethlo.time.DateTime;
import com.paulo.my_to_do.enums.EnumStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;


@Entity
@Table(name = "todo_tb")
@Getter @Setter
public class TodoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tarefa", nullable = false, length = 50)
    private String tarefa;

    @Column(name="descricao",nullable = false, columnDefinition = "TEXT")
    private String descricao;

    @Enumerated(EnumType.STRING)
    @Column(name = "status",nullable = false, length = 20)
    private EnumStatus status;

    @Column(name = "dt_inicio")
    private LocalDate dtInicio;

    @Column(name = "dt_fim")
    private LocalDate dtFim;

    @Column(name = "dt_criacao", nullable = false, updatable = false)
    private LocalDate dtCriacao;
    @PrePersist
    public void prePersist() {
        this.dtCriacao = LocalDate.now();
    }


}
