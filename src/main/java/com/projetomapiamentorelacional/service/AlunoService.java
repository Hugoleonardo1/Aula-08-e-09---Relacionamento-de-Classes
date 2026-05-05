package com.projetomapiamentorelacional.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.projetomapiamentorelacional.entity.Aluno;
import com.projetomapiamentorelacional.repository.AlunoRepository;

@Service
public class AlunoService {

		private final AlunoRepository alunoRepository;

		public AlunoService(AlunoRepository alunoRepository) {
			this.alunoRepository = alunoRepository;
		}
		
		//Query method
		public List <Aluno> buscarPorCidade (String cidade) {
			return alunoRepository.findByCidade(cidade);
		}
		
		public List <Aluno> buscarPorNome (String nome) {
			return alunoRepository.findByNome(nome);
		}

		public Aluno salvar(Aluno aluno) {
			return alunoRepository.save(aluno);
		}

		public List<Aluno> buscarTodos() {
			return alunoRepository.findAll();
		}

		public Aluno buscarPorId(Long id) {
			Optional<Aluno> alunoOptional = alunoRepository.findById(id);
			return alunoOptional.orElse(null);
		}

		public Aluno atualizar(Aluno aluno, Long id) {
			Optional<Aluno> alunoOptional = alunoRepository.findById(id);

			if (alunoOptional.isPresent()) {
				Aluno alunoBanco = alunoOptional.get();
				BeanUtils.copyProperties(aluno, alunoBanco, "id");
				return alunoRepository.save(alunoBanco);
			} else {
				return null;
			}
		}

		public boolean deletar(Long id) {
			Optional<Aluno> alunoOptional = alunoRepository.findById(id);
			if (alunoOptional.isPresent()) {
				alunoRepository.deleteById(id);
				return true;
			} else {
				return false;
			}
		}
	}

