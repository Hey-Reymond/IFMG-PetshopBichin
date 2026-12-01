package br.edu.ifmg.poo04.model;

// servico feito pelo proprio petshop
// guarda o crmv do veterinario responsavel
public class ServicoInterno extends Servico {

    private String crmv;

    public ServicoInterno() {
    }

    public ServicoInterno(int id, String descricao, double valor, String crmv) {
        super(id, descricao, valor); // chama o construtor da classe pai
        this.crmv = crmv;
    }

    // servico interno cobra so o valor base
    @Override
    public double valorFinalDoServico() {
        return getValor();
    }

    public String getCrmv() {
        return crmv;
    }

    public void setCrmv(String crmv) {
        this.crmv = crmv;
    }

    // aproveita o toString do pai e so acrescenta o que e do interno
    @Override
    public String toString() {
        return super.toString() + " - interno - crmv: " + crmv
                + " - valor final: R$ " + valorFinalDoServico();
    }
}
