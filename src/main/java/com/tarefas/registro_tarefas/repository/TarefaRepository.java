package com.tarefas.registro_tarefas.repository;

import com.tarefas.registro_tarefas.model.Tarefas;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefas,Long> {
}
