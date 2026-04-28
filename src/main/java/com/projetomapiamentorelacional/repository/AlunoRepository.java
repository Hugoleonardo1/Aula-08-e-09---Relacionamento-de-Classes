package com.projetomapiamentorelacional.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetomapiamentorelacional.entity.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

}
