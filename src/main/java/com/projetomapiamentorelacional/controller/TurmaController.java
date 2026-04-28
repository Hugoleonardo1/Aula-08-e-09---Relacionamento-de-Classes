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

import com.projetomapiamentorelacional.entity.Turma;
import com.projetomapiamentorelacional.service.TurmaService;

@RestController
@RequestMapping("/turma")
public class TurmaController {
	
		private final TurmaService turmaService;

		public TurmaController(TurmaService turmaService) {
			this.turmaService = turmaService;
		}

		@PostMapping("/")
		public ResponseEntity<Turma> salvar(@RequestBody Turma turma) {
			Turma salvarTurma = turmaService.salvar(turma);
			return ResponseEntity.status(HttpStatus.CREATED).body(salvarTurma);
		}

		@GetMapping
		public ResponseEntity<List<Turma>> buscarTodos() {
			List<Turma> turmas = turmaService.buscarTodos();
			return ResponseEntity.ok(turmas);
		}

		@GetMapping("/{id}")
		public ResponseEntity<Turma> buscarPorId(@PathVariable Long id) {
			Turma turma = turmaService.buscarPorId(id);
			if (turma != null) {
				return ResponseEntity.ok(turma);
			} else {
				return ResponseEntity.notFound().build();
			}
		}

		@PutMapping("/{id}")
		public ResponseEntity<Turma> atualizar(@PathVariable Long id, @RequestBody Turma turma) {
			Turma atualizarTurma = turmaService.atualizar(turma, id);
			if (atualizarTurma != null) {
				return ResponseEntity.ok(atualizarTurma);
			} else {
				return ResponseEntity.noContent().build();
			}
		}

		@DeleteMapping("/{id}")
		public ResponseEntity<Void> apagar(@PathVariable Long id) {
			boolean apagado = turmaService.deletar(id);
			if (apagado) {
				return ResponseEntity.noContent().build();
			} else {
				return ResponseEntity.notFound().build();
			}
		}
	}
