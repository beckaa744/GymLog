package com.becca.gymlog.repository;

import com.becca.gymlog.model.Exercicio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExercicioRepository extends JpaRepository<Exercicio, Long>{
}
