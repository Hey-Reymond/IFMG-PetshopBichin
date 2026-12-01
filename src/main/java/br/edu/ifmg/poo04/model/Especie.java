package br.edu.ifmg.poo04.model;

// especies que o petshop aceita (so animais de pequeno porte)
// com enum o usuario nao consegue digitar uma especie errada
public enum Especie {
    CAO,
    GATO,
    PASSARO,
    PEIXE;

    private Especie() {
    }
}
