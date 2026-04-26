package com.example.abbrankingdejogadores;

public class Organizador {
    Player player;
    Organizador esquerda;
    Organizador direita;

    public Organizador(Player player) {
        this.player = player;
        this.esquerda = null;
        this.direita = null;
    }
}