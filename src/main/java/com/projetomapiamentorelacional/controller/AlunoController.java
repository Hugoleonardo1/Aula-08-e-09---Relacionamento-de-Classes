package com.projetomapiamentorelacional.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetomapiamentorelacional.entity.Aluno;
import com.projetomapiamentorelacional.service.AlunoService;

@RestController
@RequestMapping("/aluno")
public class AlunoController {
		
		private final AlunoService alunoService;

		public AlunoController(AlunoService alunoService) {
			this.alunoService = alunoService;
		}
		
		//Query method
		@GetMapping("/cidade/{cidade}")
		public ResponseEntity <List<Aluno>> buscarPorCidade(@PathVariable String cidade) {
			List <Aluno> alunos = alunoService.buscarPorCidade(cidade);
			return ResponseEntity.ok(alunos);
		}
		
		@GetMapping("/cidade/{cidade}")
		public ResponseEntity <List<Aluno>> buscarPorNome(@PathVariable String nome) {
			List <Aluno> alunos = alunoService.buscarPorNome(nome);
			return ResponseEntity.ok(alunos);
		}
		
		@PostMapping("/")
		public ResponseEntity<Aluno> salvar(@RequestBody Aluno aluno) {
			Aluno salvarAluno = alunoService.salvar(aluno);
			return ResponseEntity.status(HttpStatus.CREATED).body(salvarAluno);
		}
		
		@GetMapping
		public ResponseEntity<List<Aluno>> buscarTodos() {
			List<Aluno> alunos = alunoService.buscarTodos();
			return ResponseEntity.ok(alunos);
		}

		@GetMapping("/{id}")
		public ResponseEntity<Aluno> buscarPorId(@PathVariable Long id) {
			Aluno aluno = alunoService.buscarPorId(id);
			if (aluno != null) {
				return ResponseEntity.ok(aluno);
			} else {
				return ResponseEntity.notFound().build();
			}
		}
		
		@PutMapping("/{id}")
		public ResponseEntity<Aluno> atualizar(@PathVariable Long id, @RequestBody Aluno aluno) {
			Aluno atualizarAluno = alunoService.atualizar(aluno, id);
			if (atualizarAluno != null) {
				return ResponseEntity.ok(atualizarAluno);
			} else {
				return ResponseEntity.noContent().build();
			}
		}
		
		@DeleteMapping("/{id}")
		public ResponseEntity<Void> apagar(@PathVariable Long id) {
			boolean apagado = alunoService.deletar(id);
			if (apagado) {
				return ResponseEntity.noContent().build();
			} else {
				return ResponseEntity.notFound().build();
			}
		}
	}
	