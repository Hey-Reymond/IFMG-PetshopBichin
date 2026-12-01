package br.edu.ifmg.poo04.service;

import br.edu.ifmg.poo04.model.Cliente;
import br.edu.ifmg.poo04.model.Pet;
import br.edu.ifmg.poo04.model.ServicoPrestado;
import br.edu.ifmg.poo04.repository.ServicoPrestadoRepository;

import java.time.LocalDate;
import java.util.ArrayList;

// camada de servico: aqui ficam as regras de negocio do servico prestado
// o controller chama o service, e o service chama o repository
// as regras sao:
//   1) nao pode cadastrar servico prestado no passado
//   2) nao pode informar valor negativo
public class ServicoPrestadoService {

    private ServicoPrestadoRepository repository;

    public ServicoPrestadoService(ServicoPrestadoRepository repository) {
        this.repository = repository;
    }

    // confere as regras antes de salvar
    // se alguma regra for quebrada lanca a excecao com a mensagem do erro
    private void validar(ServicoPrestado sp) {
        if (sp.getData().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("nao pode cadastrar servico prestado no passado");
        }
        if (sp.getValorCobrado() < 0) {
            throw new IllegalArgumentException("o valor cobrado nao pode ser negativo");
        }
    }

    public void adicionar(ServicoPrestado sp) {
        validar(sp);
        repository.adicionar(sp);
    }

    public boolean alterar(int id, ServicoPrestado sp) {
        validar(sp);
        return repository.alterar(id, sp);
    }

    // os metodos abaixo nao tem regra, entao so chamam o repository

    public ServicoPrestado buscarPorId(int id) {
        return repository.buscarPorId(id);
    }

    public ArrayList<ServicoPrestado> listar() {
        return repository.listar();
    }

    public boolean remover(int id) {
        return repository.remover(id);
    }

    public ArrayList<ServicoPrestado> buscarPorPeriodo(LocalDate inicio, LocalDate fim) {
        return repository.buscarPorPeriodo(inicio, fim);
    }

    public ArrayList<ServicoPrestado> buscarPorCliente(Cliente cliente) {
        return repository.buscarPorCliente(cliente);
    }

    public ArrayList<Pet> buscarBichosPorNomeDono(String nome) {
        return repository.buscarBichosPorNomeDono(nome);
    }

    public double maiorValorPorCliente(Cliente cliente) {
        return repository.maiorValorPorCliente(cliente);
    }
}
