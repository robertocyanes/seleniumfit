package com.seleniumfit.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "matriculas")
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Aluno aluno;

    @ManyToOne
    private Treino treino;

    private LocalDate dataMatricula;

    public Matricula() {
    }

    public Matricula(
            Long id,
            Aluno aluno,
            Treino treino,
            LocalDate dataMatricula
    ) {

        this.id = id;
        this.aluno = aluno;
        this.treino = treino;
        this.dataMatricula = dataMatricula;

    }

    public Long getId() {
        return id;
    }

    public void setId(
            Long id
    ) {

        this.id = id;

    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(
            Aluno aluno
    ) {

        this.aluno = aluno;

    }

    public Treino getTreino() {
        return treino;
    }

    public void setTreino(
            Treino treino
    ) {

        this.treino = treino;

    }

    public LocalDate getDataMatricula() {
        return dataMatricula;
    }

    public void setDataMatricula(
            LocalDate dataMatricula
    ) {

        this.dataMatricula = dataMatricula;

    }

}