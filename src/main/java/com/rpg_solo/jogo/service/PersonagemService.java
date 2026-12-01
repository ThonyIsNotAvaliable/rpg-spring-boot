package com.rpg_solo.jogo.service;

import com.rpg_solo.jogo.repository.InimigoRepository;
import java.util.List;

import org.springframework.stereotype.Service;

import com.rpg_solo.jogo.interfaces.Usavel;
import com.rpg_solo.jogo.model.Inimigos.Inimigo;
import com.rpg_solo.jogo.model.Itens.Item;
import com.rpg_solo.jogo.model.Itens.Pocao;
import com.rpg_solo.jogo.model.Players.Guerreiro;
import com.rpg_solo.jogo.model.Players.Mago;
import com.rpg_solo.jogo.model.Players.Personagem;
import com.rpg_solo.jogo.repository.PersonagemRepository;

@Service
public class PersonagemService {
    private final InimigoRepository inimigoRepository;

    int LIMITE_INVENTARIO = 20;

    private final PersonagemRepository repository;

    public PersonagemService(PersonagemRepository repository, InimigoRepository inimigoRepository) {
        this.repository = repository;
        this.inimigoRepository = inimigoRepository;
    }

    public Personagem criar(String nome, String tipoPersonagem) {
        Personagem personagem;

        if (tipoPersonagem.equalsIgnoreCase("GUERREIRO")) {
            personagem = new Guerreiro(nome);
        } else if (tipoPersonagem.equalsIgnoreCase("MAGO")) {
            personagem = new Mago(nome);
        } else {
            throw new RuntimeException("O personagem deve ser GUERREIRO ou MAGO");
        }

        personagem.getInventario().add(new Pocao("Poção de Vida", 10, 30));
        return repository.save(personagem);
    }

    public Personagem buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Personagem não encontrado"));
    }

    public void adicionarItem(Personagem personagem, Item item) throws Exception {
        if (personagem.getInventario().size() >= LIMITE_INVENTARIO) {
            throw new Exception("Inventário Cheio!"); // Aqui você usa sua InventarioCheioException
        }

        personagem.getInventario().add(item);
    }

    public void removerItem(Personagem personagem, Item item) {
        if (!personagem.getInventario().contains(item)) {
            throw new RuntimeException("Inventário não contém item");
        }

        personagem.getInventario().remove(item);
    }

    public void usarItem(Personagem personagem, Item item) {
        if (!personagem.getInventario().contains(item)) {
            throw new RuntimeException("Inventário não contém item");
        }

        if (item instanceof Usavel) {
            Usavel iUsavel = (Usavel) item;
            iUsavel.usar(personagem);
        }

        personagem.getInventario().remove(item);
    }

    public List<Personagem> listarVivos() {
        List<Personagem> todos = repository.findAll();

        return todos.stream().filter(p -> p.getVida() > 0).toList();
    }

    public Personagem curar(Long id) {
        Personagem personagem = buscar(id);

        if (personagem.getVida() <= 0) {
            throw new RuntimeException("Personagem morto não pode ser curado");
        }

        Item pocao = personagem.getInventario().stream().filter(item -> item instanceof Pocao).findFirst()
                .orElseThrow(() -> new RuntimeException("Nenhum item de cura disponível"));

        usarItem(personagem, pocao);

        return repository.save(personagem);
    }

    public Personagem avancar(Long Id, String direcao) {
        return buscar(Id);
    }

    public Personagem salvar(Personagem p) {
        return repository.save(p);
    }

}
