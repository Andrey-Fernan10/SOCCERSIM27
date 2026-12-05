package com.footsim;

import com.footsim.model.Clube;
import com.footsim.model.Jogador;
import com.footsim.model.Jogador.Posicao;
import com.footsim.model.Jogador.Lado;

public class Main {

    public static void main(String[] args) {

        Clube santos = new Clube();
        santos.setNome("Santos");

        Clube barcelona = new Clube();
        barcelona.setNome("Barcelona");

        Jogador neymar = new Jogador(
            "Neymar Jr.",
            Posicao.PONTA,
            "Santos",
            88,
            34,
            88,
            15000000.0,
            Lado.ESQUERDO
        );

        santos.contratarJogador(neymar);

        System.out.println("Antes da transferência:");
        System.out.println("Clube: " + neymar.getClube());

        boolean sucesso = santos.transferirJogador(
            neymar,
            barcelona
        );

        System.out.println("\nTransferência realizada: " + sucesso);

        System.out.println("Depois da transferência:");
        System.out.println("Clube: " + neymar.getClube());

        System.out.println("\nElenco do Santos: " + santos.getElenco().size());
        System.out.println("Elenco do Barcelona: " + barcelona.getElenco().size());
    }
}