package br.edu.ifmg.poo04.model;

// servico feito por um profissional terceirizado (ex: acupuntura)
// alem do valor base tem o valor que o terceirizado cobra
public class ServicoExterno extends Servico {

    private double valorTerceirizado;

    public ServicoExterno() {
    }

    public ServicoExterno(int id, String descricao, double valor, double valorTerceirizado) {
        super(id, descricao, valor);
        this.valorTerceirizado = valorTerceirizado;
    }

    // servico externo cobra o valor base mais o valor do terceirizado
    @Override
    public double valorFinalDoServico() {
        return getValor() + valorTerceirizado;
    }

    public double getValorTerceirizado() {
        return valorTerceirizado;
    }

    public void setValorTerceirizado(double valorTerceirizado) {
        this.valorTerceirizado = valorTerceirizado;
    }

    @Override
    public String toString() {
        return super.toString() + " - externo - terceirizado: R$ " + valorTerceirizado
                + " - valor final: R$ " + valorFinalDoServico();
    }
}
