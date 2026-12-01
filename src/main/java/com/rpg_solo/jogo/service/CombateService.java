package com.rpg_solo.jogo.service;

import org.springframework.stereotype.Service;

import com.rpg_solo.jogo.model.Inimigos.Inimigo;
import com.rpg_solo.jogo.model.Players.Personagem;

@Service
public class CombateService {

    private final PersonagemService personagemService;
    private Inimigo inimigoAtual;

    public CombateService(PersonagemService personagemService) {
        this.personagemService = personagemService;
    }

    public String executarAtaque(Long personagemId) {

        Personagem jogador = personagemService.buscar(personagemId);

        if (jogador.getVida() <= 0) {
            throw new RuntimeException("Personagem morto não pode atacar!");
        }

        if (inimigoAtual == null || !inimigoAtual.estaVivo()) {
            throw new RuntimeException(
                    "O inimigo já está morto ou não há inimigos neste cenário. Avance para o próximo cenário!");
        }

        String relatorio = personagemAtacar(jogador, inimigoAtual);

        if (inimigoAtual.estaVivo()) {
            relatorio += "\n" + inimigoAtacar(inimigoAtual, jogador);
        } else {
            relatorio += "\n" + inimigoAtual.getNome() + " foi derrotado!";
        }

        personagemService.salvar(jogador);
        return relatorio;
    }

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

    public void definirInimigoAtual(Inimigo inimigo) {
        this.inimigoAtual = inimigo;
    }
}
