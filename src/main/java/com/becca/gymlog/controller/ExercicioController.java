package com.becca.gymlog.controller;

import com.becca.gymlog.model.Exercicio;
import com.becca.gymlog.service.ExercicioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/exercicios")
public class ExercicioController {

    private final ExercicioService exercicioService;

    public ExercicioController(ExercicioService exercicioService){
        this.exercicioService = exercicioService;
    }

    @GetMapping
    public List<Exercicio> listar() {
        return exercicioService.listarTodos();
    }

    @GetMapping("/{id}")
    public Exercicio buscar(@PathVariable Long id){
        return exercicioService.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<Exercicio> criar(@Valid @RequestBody Exercicio exercicio) {
        Exercicio salvo = exercicioService.criar(exercicio);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }
}
