package com.footsim.model;

import java.util.ArrayList;
import java.util.List;

public class Clube {

    private String nome;
    private String estadio;
    private Integer capacidade;
    private String pais;
    private String liga;
    private String divisao;
    private Integer reputacao;
    private Double orcamento;
    private Tecnico tecnico;
    private List<Jogador> elenco;

    public Clube() {
        this.elenco = new ArrayList<>();
    }

    public Clube(String nome, String estadio, Integer capacidade, String pais, String liga, String divisao, Integer reputacao, Double orcamento) {
        this.nome = nome;
        this.estadio = estadio;
        this.capacidade = capacidade;
        this.pais = pais;
        this.liga = liga;
        this.divisao = divisao;
        this.reputacao = reputacao;
        this.orcamento = orcamento;
        this.elenco = new ArrayList<>();
    }

public boolean contratarJogador(Jogador jogador) {

    if (jogador == null) {
        return false;
    }

    if (elenco.contains(jogador)) {
        return false;
    }

    if (jogador.getClube() != null &&
        !jogador.getClube().isBlank() &&
        !jogador.getClube().equals(this.nome)) {
        return false;
    }

        this.elenco.add(jogador);
        jogador.setClube(this.nome);

        return true;
}

    public boolean dispensarJogador(Jogador jogador) {

        if (jogador == null) {
            return false;
        }

        if (this.elenco.remove(jogador)) {

            jogador.setClube(null);

            return true;
        }

        return false;
}

    public boolean transferirJogador(Jogador jogador, Clube destino) {

    if (jogador == null || destino == null) {
        return false;
    }

    if (this == destino) {
        return false;
    }

    if (!this.elenco.contains(jogador)) {
        return false;
    }

    if (destino.elenco.contains(jogador)) {
        return false;
    }

    this.elenco.remove(jogador);

    destino.elenco.add(jogador);

    jogador.setClube(destino.getNome());

    return true;
}

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEstadio() {
        return estadio;
    }

    public void setEstadio(String estadio) {
        this.estadio = estadio;
    }

    public Integer getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(Integer capacidade) {
        this.capacidade = capacidade;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getLiga() {
        return liga;
    }

    public void setLiga(String liga) {
        this.liga = liga;
    }

    public String getDivisao() {
        return divisao;
    }

    public void setDivisao(String divisao) {
        this.divisao = divisao;
    }

    public Integer getReputacao() {
        return reputacao;
    }

    public void setReputacao(Integer reputacao) {
        this.reputacao = reputacao;
    }

    public Double getOrcamento() {
        return orcamento;
    }

    public void setOrcamento(Double orcamento) {
        this.orcamento = orcamento;
    }

    public Tecnico getTecnico() {
        return tecnico;
    }

    public void setTecnico(Tecnico tecnico) {
        this.tecnico = tecnico;
    }

    public List<Jogador> getElenco() {
        return elenco;
    }

    public void setElenco(List<Jogador> elenco) {
        this.elenco = elenco;
    }
}