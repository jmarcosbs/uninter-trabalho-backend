package com.joao.trabalhobackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.joao.trabalhobackend.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}