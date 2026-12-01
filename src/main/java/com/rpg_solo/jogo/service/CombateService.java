package com.rpg_solo.jogo.service;

import org.springframework.stereotype.Service;

import com.rpg_solo.jogo.model.Inimigos.Inimigo;
import com.rpg_solo.jogo.model.Players.Personagem;

@Service
public class CombateService {
    public String inimigoAtacar(Inimigo inimigo, Personagem alvo) {
        if (!inimigo.estaVivo()) {
            return (inimigo.getNome() + " está morto e não pode atacar!");
        }

        alvo.receberDano(inimigo.getDano());

        return (inimigo.getNome() + " ataca " + alvo.getNome() + "!\n" +
                alvo.getNome() + " agora tem " + alvo.getVida() + " de vida.");
    }

    public String personagemAtacar(Personagem jogador, Inimigo alvo) {

        int dano = jogador.atacar();
        alvo.receberDano(dano);

        return (jogador.getNome() + " ataca " + alvo.getNome() + "!\n" +
                alvo.getNome() + " agora tem " + alvo.getVida() + " de vida.");
    }
}
