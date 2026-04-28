package com.projetomapiamentorelacional.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.projetomapiamentorelacional.entity.Turma;
import com.projetomapiamentorelacional.repository.TurmaRepository;

@Service
public class TurmaService {

	private final TurmaRepository turmaRepository;

	public TurmaService(TurmaRepository turmaRepository) {
		this.turmaRepository = turmaRepository;
	}

	public Turma salvar(Turma turma) {
		return turmaRepository.save(turma);
	}

	public List<Turma> buscarTodos() {
		return turmaRepository.findAll();
	}

	public Turma buscarPorId(Long id) {
		Optional<Turma> turmaOptional = turmaRepository.findById(id);
		return turmaOptional.orElse(null);
	}

	public Turma atualizar(Turma turma, Long id) {
		Optional<Turma> turmaOptional = turmaRepository.findById(id);

		if (turmaOptional.isPresent()) {
			Turma turmaBanco = turmaOptional.get();
			BeanUtils.copyProperties(turmaOptional, turmaBanco, "id");
			return turmaRepository.save(turmaBanco);
		} else {
			return null;
		}
	}

	public boolean deletar(Long id) {
		Optional<Turma> turmaOptional = turmaRepository.findById(id);
		if (turmaOptional.isPresent()) {
			turmaRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}
}
