package com.becca.gymlog.service;

import com.becca.gymlog.exception.RecursoNaoEncontradoException;
import com.becca.gymlog.model.Exercicio;
import com.becca.gymlog.repository.ExercicioRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ExercicioService {

    private final ExercicioRepository exercicioRepository;

    public ExercicioService(ExercicioRepository exercicioRepository){
        this.exercicioRepository = exercicioRepository;
    }

    public Exercicio criar(Exercicio exercicio){
        return exercicioRepository.save(exercicio);
    }

    public List<Exercicio> listarTodos(){
        return exercicioRepository.findAll();
    }

    public Exercicio buscarPorId(Long id){
        return exercicioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Exercício não encontrado: " + id));
    }
}

