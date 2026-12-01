package com.rpg_solo.jogo.model.Itens;

import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_item")
public abstract class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private int valor;

    public Item() {
    }

    public Item(String nome, int valor) {
        this.nome = nome;
        this.valor = valor;
    }

    public int get_valor() {
        return valor;
    }

    public String get_nome() {
        return nome;
    }

    @Override
    public boolean equals(Object object) {

        if (this == object) {
            return true;
        }

        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Item item = (Item) object;
        if (java.util.Objects.equals(this.nome, item.get_nome()) && this.valor == item.get_valor()) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.nome, this.valor);
    }
}
