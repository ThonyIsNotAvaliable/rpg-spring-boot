package com.rpg_solo.jogo.controller;

import java.util.List;
import java.util.concurrent.ExecutionException;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rpg_solo.jogo.model.Players.Personagem;
import com.rpg_solo.jogo.service.PersonagemService;

@RestController
@RequestMapping("/personagens")
public class PersonagemController {

    private final PersonagemService service;

    public PersonagemController(PersonagemService service) {
        this.service = service;
    }

    @PostMapping
    public Personagem criar(@RequestParam String nome, @RequestParam String classe) throws Exception {
        return service.criar(nome, classe);
    }

    @GetMapping("/{id}")
    public Personagem buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @GetMapping
    public List<Personagem> listar() {
        return service.listarVivos();
    }

    @PostMapping("/{id}/curar")
    public Personagem curar(@PathVariable Long id) {
        return service.curar(id);
    }

    @PostMapping("/{id}/avancar")
    public Personagem avancar(@PathVariable Long id, @RequestParam String direcao) {
        return service.avancar(id, direcao);
    }

}