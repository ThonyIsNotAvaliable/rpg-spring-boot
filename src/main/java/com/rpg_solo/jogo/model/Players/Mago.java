package com.rpg_solo.jogo.model.Players;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("MAGO")
public class Mago extends Personagem {
    private int danoMagico;
    private int mana;

    public Mago() {
    };

    public Mago(String nome) {
        super(nome, 80);
        this.danoMagico = 15;
        this.mana = 100;

    }

    @Override
    public int atacar() {
        if (mana >= 15) {
            mana -= 15;
            return super.getDano() + danoMagico;
        } else
            return super.getDano();

    }
}
