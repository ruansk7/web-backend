package com.sauloruan.uninter.web_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sauloruan.uninter.web_backend.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}
