package com.tarefas.registro_tarefas.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data //LOMBOK : cria os getter e setters e toStyring()e etc.
@Entity //avisa que a class é uma entidade do banco de dados
public class Tarefas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)/// Avisa que o ID será gerado pelo banco (auto-incremento)
    private Long id;
    private String nome;              // Nome da pessoa ou responsável
    private String tarefa;            // Descrição da tarefa
    private String horaInvestida;     // Tempo dedicado

    // Campos adicionais
    private LocalDate prazo;          // Data limite da tarefa
    private String prioridade;        // Ex: BAIXA, MÉDIA, ALTA
    private String status;            // Ex: PENDENTE, EM ANDAMENTO, CONCLUÍDA
    private LocalDateTime dataCriacao; // Quando a tarefa foi criada
    private LocalDateTime ultimaAtualizacao; // Quando foi alterada pela última vez
    private String categoria;         // Ex: Trabalho, Estudo, Pessoal
    private String observacoes;       // Notas adicionais


}
