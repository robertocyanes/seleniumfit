package com.seleniumfit.dto;

public class AlunoDTO {

    private Long id;
    private String nome;
    private Integer idade;
    private String plano;

    public AlunoDTO() {
    }

    public AlunoDTO(
            Long id,
            String nome,
            Integer idade,
            String plano
    ) {

        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.plano = plano;

    }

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

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public String getPlano() {
        return plano;
    }

    public void setPlano(String plano) {
        this.plano = plano;
    }

}