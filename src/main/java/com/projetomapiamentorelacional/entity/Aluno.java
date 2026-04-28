package com.projetomapiamentorelacional.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "aluno")
public class Aluno {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotNull
	@NotBlank
	(message = "Insira sua cidade")
	@Column
	private String cidade;
	
	@NotNull
	@NotBlank
	@Column
	@Email (message = "Insira seu e-mail")
	private String email;
	
	@NotNull
	@NotBlank (message = "Insira seu nome completo")
	@Column 
	private String nome;
	
	@NotNull
	@NotBlank
	@Column
	private String ra;
	
	@NotNull
	@NotBlank
	(message = "Insira sua renda mensal")
	@Column
	private double renda;
	
	@NotNull
	@NotBlank
	(message = "Insira o seu telefone")
	@Column
	private String telefone;
	
	@ManyToOne
	@JoinColumn (name = "turma_id")
	private Turma turma;
	
}
