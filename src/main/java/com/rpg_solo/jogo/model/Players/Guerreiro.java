package com.rpg_solo.jogo.model.Players;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("GUERREIRO")
public class Guerreiro extends Personagem {
    private int forcaExtra;

    public Guerreiro() {
    };

    public Guerreiro(String nome) {
        super(nome, 150);
        forcaExtra = 15;
    }

    @Override
    public int atacar() {
        return super.getDano() + forcaExtra;
    }
}
