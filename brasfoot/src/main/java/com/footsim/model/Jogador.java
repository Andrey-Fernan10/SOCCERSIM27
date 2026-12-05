package com.footsim.model;
import java.util.EnumMap;
import java.util.Map;

public class Jogador {

    public enum Lado {
        ESQUERDO("E", "Esquerdo"),
        DIREITO("D", "Direito");

        private final String sigla;
        private final String descricao;

        Lado(String sigla, String descricao) {
            this.sigla = sigla;
            this.descricao = descricao;
        }

        public String getSigla() {
            return sigla;
        }

        public String getDescricao() {
            return descricao;
        }
    }

    public enum Atributo {
    DEFESA,
    REFLEXO,
    POSICIONAMENTO,
    SAIDA_GOL,
    MARCACAO,
    DESARME,
    CABECEIO,
    CRUZAMENTO,
    VELOCIDADE,
    RESISTENCIA,
    PASSE,
    VISAO_JOGO,
    DRIBLE,
    FINALIZACAO,
    FORCA_FISICA
}

    public enum Posicao {
        GOLEIRO("GOL", "Goleiro"),
        ZAGUEIRO("ZAG", "Zagueiro"),
        LATERAL_ESQUERDO("LE", "Lateral Esquerdo"),
        LATERAL_DIREITO("LD", "Lateral Direito"),
        MEIA_LIGACAO("ML", "Meia de Ligação"),
        VOLANTE("VOL", "Volante"),
        MEIA("MEI", "Meia"),
        PONTA("PTA", "Ponta"),
        SEGUNDO_ATACANTE("SA", "Segundo Atacante"),
        ATACANTE("ATA", "Atacante");

        private final String sigla;
        private final String descricao;

        Posicao(String sigla, String descricao) {
            this.sigla = sigla;
            this.descricao = descricao;
        }

        public String getSigla() {
            return sigla;
        }

        public String getDescricao() {
            return descricao;
        }
    }

    private String nome;
    private Posicao posicao;
    private Lado lado;
    private String clube;
    private Integer forca;
    private Integer idade;
    private Integer potencial;
    private Double preco;
    private Map<Atributo, Integer> atributos;

    public Jogador() {
        this.atributos = new EnumMap<>(Atributo.class);
        
    }

    public Jogador(String nome, Posicao posicao, String clube, Integer forca, Integer idade, Integer potencial, Double preco, Lado lado) {
        this.nome = nome;
        this.posicao = posicao;
        this.clube = clube;
        this.forca = forca;
        this.idade = idade;
        this.potencial = potencial;
        this.preco = preco;
        this.lado = lado;
    }

    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Posicao getPosicao() {
        return posicao;
    }

    public void setPosicao(Posicao posicao) {
        this.posicao = posicao;
    }

    public Lado getLado() {
        return lado;
    }

    public void setLado(Lado lado) {
        this.lado = lado;
    }

    public String getClube() {
        return clube;
    }

    public void setClube(String clube) {
        this.clube = clube;
    }

    public Integer getForca() {
        return forca;
    }

    public void setForca(Integer forca) {
        this.forca = forca;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public Integer getPotencial() {
        return potencial;
    }

    public void setPotencial(Integer potencial) {
        this.potencial = potencial;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }
}