package com.example.abbrankingdejogadores;

public class Ranking {
    Organizador raiz;

    public void inserir(Player p) {
        raiz = inserir(raiz, p);
    }

    private Organizador inserir(Organizador atual, Player p) {
        if (atual == null) {
            return new Organizador(p);
        }
        if (p.getRanking() < atual.player.getRanking()) {
            atual.esquerda = inserir(atual.esquerda, p);
        } else if (p.getRanking() > atual.player.getRanking()) {
            atual.direita = inserir(atual.direita, p);
        }
        return atual;
    }

    public boolean buscar(String nome) {
        return buscar(raiz, nome) != null;
    }

    private Organizador buscar(Organizador atual, String nome) {
        if (atual == null) return null;
        if (atual.player.getNickname().equalsIgnoreCase(nome)) return atual;
        Organizador esq = buscar(atual.esquerda, nome);
        if (esq != null) return esq;
        return buscar(atual.direita, nome);
    }

    public Player remover(String nome) {
        Organizador alvo = buscar(raiz, nome);
        if (alvo != null) {
            Player p = alvo.player;
            raiz = remover(raiz, p.getRanking());
            return p;
        }
        return null;
    }

    private Organizador remover(Organizador atual, int ranking) {
        if (atual == null) return null;
        if (ranking < atual.player.getRanking()) {
            atual.esquerda = remover(atual.esquerda, ranking);
        } else if (ranking > atual.player.getRanking()) {
            atual.direita = remover(atual.direita, ranking);
        } else {
            if (atual.esquerda == null) return atual.direita;
            if (atual.direita == null) return atual.esquerda;
            Organizador sucessor = encontrarMenor(atual.direita);
            atual.player = sucessor.player;
            atual.direita = remover(atual.direita, sucessor.player.getRanking());
        }
        return atual;
    }

    private Organizador encontrarMenor(Organizador no) {
        while (no.esquerda != null) no = no.esquerda;
        return no;
    }

    public int getHeight() {
        return getHeight(raiz);
    }

    private int getHeight(Organizador node) {
        if (node == null) return 0;
        return 1 + Math.max(getHeight(node.esquerda), getHeight(node.direita));
    }
}