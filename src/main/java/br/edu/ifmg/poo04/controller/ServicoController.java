package br.edu.ifmg.poo04.controller;

import br.edu.ifmg.poo04.model.Servico;
import br.edu.ifmg.poo04.model.ServicoExterno;
import br.edu.ifmg.poo04.model.ServicoInterno;
import br.edu.ifmg.poo04.repository.ServicoRepository;

import java.util.ArrayList;

// controller dos servicos oferecidos, so repassa as chamadas pro repositorio
public class ServicoController {

    private ServicoRepository repository;

    public ServicoController(ServicoRepository repository) {
        this.repository = repository;
    }

    // se veio crmv o servico e interno, senao e externo
    // aqui o controller decide qual classe filha criar
    public void adicionar(int id, String descricao, double valor, String responsavel, double valorTerceirizado) {
        Servico servico;

        if (responsavel == null || responsavel.isBlank()) {
            servico = new ServicoExterno(id, descricao, valor, valorTerceirizado);
        } else {
            servico = new ServicoInterno(id, descricao, valor, responsavel);
        }

        repository.adicionar(servico);
    }

    public Servico buscar(int id) {
        return repository.buscarPorId(id);
    }

    public ArrayList<Servico> listar() {
        return repository.listar();
    }

    public boolean remover(int id) {
        return repository.remover(id);
    }
}
