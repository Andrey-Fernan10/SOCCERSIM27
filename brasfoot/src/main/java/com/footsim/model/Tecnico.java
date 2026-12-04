package com.footsim.model;

public class Tecnico {

    public enum Formacao {
        F_4_4_2("4-4-2"),
        F_4_3_1_2("4-3-1-2"),
        F_3_4_3("3-4-3"),
        F_4_5_1("4-5-1"),
        F_4_3_3("4-3-3"),
        F_4_2_3_1("4-2-3-1"),
        F_3_5_2("3-5-2"),
        F_5_3_2("5-3-2");

        private final String descricao;

        Formacao(String descricao) {
            this.descricao = descricao;
        }

        public String getDescricao() {
            return descricao;
        }
    }

    public enum EstiloJogo {
        OFENSIVO("Ofensivo"),
        EQUILIBRADO("Equilibrado"),
        DEFENSIVO("Defensivo"),
        CONTRA_ATAQUE("Contra-ataque");

        private final String descricao;

        EstiloJogo(String descricao) {
            this.descricao = descricao;
        }

        public String getDescricao() {
            return descricao;
        }
    }

    private String nome;
    private Integer idade;
    private String nacionalidade;
    private Integer nivel;
    private Formacao formacaoPreferida;
    private EstiloJogo estiloJogo;
    private Double salario;
    private String clube;

    public Tecnico() {
    }

    public Tecnico(String nome, Integer idade, String nacionalidade, Integer nivel, Formacao formacaoPreferida, EstiloJogo estiloJogo, Double salario, String clube) {
        this.nome = nome;
        this.idade = idade;
        this.nacionalidade = nacionalidade;
        this.nivel = nivel;
        this.formacaoPreferida = formacaoPreferida;
        this.estiloJogo = estiloJogo;
        this.salario = salario;
        this.clube = clube;
    }

}