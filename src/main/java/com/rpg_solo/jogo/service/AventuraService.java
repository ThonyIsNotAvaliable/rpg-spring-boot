package com.rpg_solo.jogo.service;

import java.util.HashMap;

import org.springframework.stereotype.Service;

import com.rpg_solo.jogo.model.Arvore.NoDecisao;
import com.rpg_solo.jogo.model.Inimigos.Goblin;
import com.rpg_solo.jogo.model.Itens.Pocao;
import com.rpg_solo.jogo.model.Players.Personagem;

import jakarta.annotation.PostConstruct;

@Service
public class AventuraService {
    private final PersonagemService personagemService;
    private final CombateService combateService;

    private NoDecisao raiz;
    private HashMap<Long, NoDecisao> posicaoJogadores = new HashMap<>();

    public AventuraService(PersonagemService personagemService, CombateService combateService) {
        this.personagemService = personagemService;
        this.combateService = combateService;
    }

    @PostConstruct
    public void montarArvore() {
        NoDecisao inicio = new NoDecisao(
                "Entrada da Floresta",
                "Você vê dois caminhos. À esquerda, grunhidos, à direita, uma luz fraca.",
                null,
                null);

        NoDecisao caverna = new NoDecisao(
                "Caverna do Goblin",
                "Um Goblin aparece e bloqueia seu caminho.",
                new Goblin("Goblin"),
                null);

        NoDecisao altar = new NoDecisao(
                "Altar Abandonado",
                "Você encontra um santuário antigo e nele, uma poção de vida.",
                null,
                new Pocao("Poção de Vida", 10, 20));

        NoDecisao saidaVitoria = new NoDecisao(
                "Clareira Final",
                "Você foi capaz de atravessar os perigos e chegou a um lugar seguro.",
                null,
                null);

        NoDecisao armadilhaFim = new NoDecisao(
                "Abismo Sem Saída",
                "O chão não aguenta o seu peso e você encontra seu fim.",
                null,
                null);

        // Ligando cada nó para fazer a estrutura da árvore
        inicio.setEsquerda(caverna);
        inicio.setDireita(altar);

        caverna.setEsquerda(armadilhaFim);
        caverna.setDireita(saidaVitoria);

        altar.setEsquerda(saidaVitoria);
        altar.setDireita(armadilhaFim);

        this.raiz = inicio;
    }

    public String avancar(Long idPersonagem, String direcao) {
        Personagem jogador = personagemService.buscar(idPersonagem);

        if (jogador.getVida() <= 0) {
            throw new RuntimeException("Personagem morto não pode avançar na aventura.");
        }

        NoDecisao noAtual = posicaoJogadores.getOrDefault(idPersonagem, raiz);

        if (noAtual.ehFolha()) {
            throw new RuntimeException("Você já chegou ao fim deste caminho.");
        }

        NoDecisao proximoNo;
        if (direcao.equalsIgnoreCase("esquerda")) {
            proximoNo = noAtual.getEsquerda();
        } else if (direcao.equalsIgnoreCase("direita")) {
            proximoNo = noAtual.getDireita();
        } else {
            throw new RuntimeException("Direção inválida. Escolha 'esquerda' ou 'direita'.");
        }

        if (proximoNo == null) {
            throw new RuntimeException("Não há passagem nessa direção.");
        }

        posicaoJogadores.put(idPersonagem, proximoNo);

        // Coloca o inimigo do cenário no combate service
        if (proximoNo.getInimigo() != null) {
            combateService.definirInimigoAtual(proximoNo.getInimigo());
        }

        // Adiciona a recompensa no inventário
        if (proximoNo.getRecompensa() != null) {
            jogador.getInventario().add(proximoNo.getRecompensa());
            personagemService.salvar(jogador);
        }

        String resposta = proximoNo.getTitulo() + ": " + proximoNo.getDescricao();

        if (proximoNo.ehFolha()) {
            resposta += "\n[FIM DA AVENTURA]";
        }

        return resposta;
    }
}
