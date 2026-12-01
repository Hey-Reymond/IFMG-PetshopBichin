package br.edu.ifmg.poo04.controller;

import br.edu.ifmg.poo04.model.Cliente;
import br.edu.ifmg.poo04.model.Pet;
import br.edu.ifmg.poo04.model.Servico;
import br.edu.ifmg.poo04.model.ServicoPrestado;
import br.edu.ifmg.poo04.repository.PetRepository;
import br.edu.ifmg.poo04.repository.ServicoRepository;
import br.edu.ifmg.poo04.service.ServicoPrestadoService;

import java.time.LocalDate;
import java.util.ArrayList;

// controller dos servicos prestados
// na versao 2 ele nao fala mais direto com o repository de servico prestado,
// ele chama o service, que e onde ficam as regras
// os repositorios de pet e servico continuam aqui pra achar os objetos pelo id
public class ServicoPrestadoController {

    private ServicoPrestadoService service;
    private PetRepository repositoryPet;
    private ServicoRepository repositoryServico;

    public ServicoPrestadoController(ServicoPrestadoService service,
                                     PetRepository repositoryPet,
                                     ServicoRepository repositoryServico) {
        this.service = service;
        this.repositoryPet = repositoryPet;
        this.repositoryServico = repositoryServico;
    }

    // monta o atendimento e manda pro service
    // retorna false se o pet ou o servico nao existirem
    // se a data ou o valor quebrarem as regras o service lanca a excecao
    public boolean adicionar(int id, int idPet, int idServico, double valorCobrado, LocalDate data) {
        Pet pet = repositoryPet.buscarPorId(idPet);
        Servico servico = repositoryServico.buscarPorId(idServico);

        if (pet == null || servico == null) {
            return false;
        }

        service.adicionar(new ServicoPrestado(id, pet, servico, valorCobrado, data));
        return true;
    }

    public boolean alterar(int id, ServicoPrestado sp) {
        return service.alterar(id, sp);
    }

    public ServicoPrestado buscar(int id) {
        return service.buscarPorId(id);
    }

    public ArrayList<ServicoPrestado> listar() {
        return service.listar();
    }

    public boolean removerServicoPrestado(int id) {
        return service.remover(id);
    }

    public ArrayList<ServicoPrestado> buscarPorPeriodo(LocalDate inicio, LocalDate fim) {
        return service.buscarPorPeriodo(inicio, fim);
    }

    public ArrayList<ServicoPrestado> buscarPorCliente(Cliente cliente) {
        return service.buscarPorCliente(cliente);
    }

    public ArrayList<Pet> buscarBichosPorNomeDono(String nome) {
        return service.buscarBichosPorNomeDono(nome);
    }

    public double maiorValorPorCliente(Cliente cliente) {
        return service.maiorValorPorCliente(cliente);
    }
}
