package com.rpg_solo.jogo.model.Arvore;

import com.rpg_solo.jogo.model.Inimigos.Inimigo;
import com.rpg_solo.jogo.model.Itens.Item;

public class NoDecisao {
    String titulo, descricao;
    Inimigo inimigo;
    Item recompensa;
    NoDecisao esquerda, direita;

    public NoDecisao(String titulo, String descricao, Inimigo inimigo, Item recompensa, NoDecisao esquerda,
            NoDecisao direita) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.inimigo = inimigo;
        this.recompensa = recompensa;
        this.esquerda = esquerda;
        this.direita = direita;
    }

    public NoDecisao(String titulo, String descricao, Inimigo inimigo, Item recompensa) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.inimigo = inimigo;
        this.recompensa = recompensa;
    }

    public boolean ehFolha() {
        return (esquerda == null && direita == null);
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Inimigo getInimigo() {
        return inimigo;
    }

    public void setInimigo(Inimigo inimigo) {
        this.inimigo = inimigo;
    }

    public Item getRecompensa() {
        return recompensa;
    }

    public void setRecompensa(Item recompensa) {
        this.recompensa = recompensa;
    }

    public NoDecisao getEsquerda() {
        return esquerda;
    }

    public void setEsquerda(NoDecisao esquerda) {
        this.esquerda = esquerda;
    }

    public NoDecisao getDireita() {
        return direita;
    }

    public void setDireita(NoDecisao direita) {
        this.direita = direita;
    }

}
