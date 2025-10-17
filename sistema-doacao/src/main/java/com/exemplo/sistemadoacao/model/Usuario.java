package com.exemplo.sistemadoacao.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "usuarios")
public class Usuario {
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(nullable = false, length = 100)
	    private String nome;

	    @Column(nullable = false, unique = true, length = 100)
	    private String email;

	    @Column(nullable = false)
	    private String senha;

	    @Column(nullable = false, unique = true, length = 14)
	    private String cpf;

	    @Column(length = 3)
	    private String tipoSanguineo;

	    @Column(length = 20)
	    private String telefone;

	    @Column(length = 255)
	    private String endereco;

	    private LocalDate dataNascimento;

	    @Enumerated(EnumType.STRING)
	    @Column(nullable = false, length = 20)
	    private Papel papel;

	    // 🔹 Construtores
	    public Usuario() {}

	    public Usuario(String nome, String email, String senha, String cpf, String tipoSanguineo,
	                   String telefone, String endereco, LocalDate dataNascimento, Papel papel) {
	        this.nome = nome;
	        this.email = email;
	        this.senha = senha;
	        this.cpf = cpf;
	        this.tipoSanguineo = tipoSanguineo;
	        this.telefone = telefone;
	        this.endereco = endereco;
	        this.dataNascimento = dataNascimento;
	        this.papel = papel;
	    }

	    // 🔹 Getters e Setters
	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public String getNome() {
	        return nome;
	    }

	    public void setNome(String nome) {
	        this.nome = nome;
	    }

	    public String getEmail() {
	        return email;
	    }

	    public void setEmail(String email) {
	        this.email = email;
	    }

	    public String getSenha() {
	        return senha;
	    }

	    public void setSenha(String senha) {
	        this.senha = senha;
	    }

	    public String getCpf() {
	        return cpf;
	    }

	    public void setCpf(String cpf) {
	        this.cpf = cpf;
	    }

	    public String getTipoSanguineo() {
	        return tipoSanguineo;
	    }

	    public void setTipoSanguineo(String tipoSanguineo) {
	        this.tipoSanguineo = tipoSanguineo;
	    }

	    public String getTelefone() {
	        return telefone;
	    }

	    public void setTelefone(String telefone) {
	        this.telefone = telefone;
	    }

	    public String getEndereco() {
	        return endereco;
	    }

	    public void setEndereco(String endereco) {
	        this.endereco = endereco;
	    }

	    public LocalDate getDataNascimento() {
	        return dataNascimento;
	    }

	    public void setDataNascimento(LocalDate dataNascimento) {
	        this.dataNascimento = dataNascimento;
	    }

	    public Papel getPapel() {
	        return papel;
	    }

	    public void setPapel(Papel papel) {
	        this.papel = papel;
	    }
}
