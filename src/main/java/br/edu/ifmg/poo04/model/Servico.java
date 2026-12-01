package br.edu.ifmg.poo04.model;

// servico oferecido pelo petshop (banho, tosa, consulta...)
// a classe e abstrata porque todo servico tem que ser interno ou externo,
// nao da pra criar um "servico" generico com new Servico()
public abstract class Servico {

    private int id;
    private String descricao;
    private double valor; // valor base do servico

    public Servico() {
    }

    public Servico(int id, String descricao, double valor) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
    }

    // cada tipo de servico calcula o valor final do seu jeito
    // por isso o metodo e abstrato e as classes filhas sao obrigadas a implementar
    public abstract double valorFinalDoServico();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Servico)) {
            return false;
        }
        Servico outro = (Servico) obj;
        return this.id == outro.id;
    }

    @Override
    public int hashCode() {
        return id;
    }

    @Override
    public String toString() {
        return "Servico " + id + " - " + descricao + " - valor base: R$ " + valor;
    }
}
