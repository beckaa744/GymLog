package com.becca.gymlog.controller;

import com.becca.gymlog.model.Exercicio;
import com.becca.gymlog.service.ExercicioService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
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
}
