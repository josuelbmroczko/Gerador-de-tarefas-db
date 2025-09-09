package com.tarefas.registro_tarefas.controller;

import com.tarefas.registro_tarefas.model.Tarefas;
import com.tarefas.registro_tarefas.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tarefas")
public class TarefaController {
    @Autowired // Injeção de Dependência: O Spring nos dá uma instância do repositório
    private TarefaRepository tarefaRepository;

    @GetMapping
    public List<Tarefas> listarTodos(){
        return tarefaRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Tarefas> criarTarefa(@RequestBody Tarefas novaTarefa){
        Tarefas tarefaSalva = tarefaRepository.save(novaTarefa);
        return new ResponseEntity<>(tarefaSalva, HttpStatus.CREATED);
    }
}
