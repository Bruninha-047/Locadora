package org.example;

import org.example.dao.AluguelDAO;
import org.example.dao.ClienteDAO;
import org.example.dao.FilmeDAO;
import org.example.models.Aluguel;
import org.example.models.AluguelDevolucao;
import org.example.models.Cliente;
import org.example.models.Filme;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        inicio();
    }

    public static void inicio(){

        boolean sair = false;

        System.out.println("===============MENU===============");
        System.out.println("1 - Cadastrar Cliente");
        System.out.println("2 - Cadastrar Filme");
        System.out.println("3 - Realizar Aluguel");
        System.out.println("4 - Devolver Filme");
        System.out.println("5 - Listar todos os clientes");
        System.out.println("6 - Listar todos os filmes");
        System.out.println("7 - Listar todos os aluguéis");
        System.out.println("8 - Listar aluguéis pendentes");
        System.out.println("9 - Listar filmes por clientes");
        System.out.println("10 - Listar clientes por filmes");
        System.out.println("0 - Sair");

        int opcao = SC.nextInt();
        SC.nextLine();

        switch (opcao){
            case 1: { cadastrarCliente();
                break;
            }
            case 2: {
                cadastrarFilme();
                break;
            }
            case 3: {
                alugarFilme();
                break;
            }
            case 4: {
                devolverFilme();
                break;
            }
            case 5: {
                listarClientes();
                break;
            }
            case 6: {
                listarFilmes();
                break;
            }
            case 7: {
                listarTodosAlugueis();
                break;
            }
            case 8: {
                alugueisPendentes();
                break;
            }
            case 0: {
                sair = true;
                break;
            }
        }
        if(!sair){
            inicio();
        }
    }

    public static void cadastrarCliente(){

        System.out.println("Digite o nome do cliente: ");
        String nome = SC.nextLine();

        System.out.println("Digite o email do cliente: ");
        String email = SC.nextLine();

        Cliente cliente = new Cliente(nome, email);

        ClienteDAO dao = new ClienteDAO();

        dao.cadastrarCliente(cliente);
    }

    public static void cadastrarFilme(){

        System.out.println("Digite o título do filme: ");
        String titulo = SC.nextLine();

        System.out.println("Digite o gênero do filme: ");
        String genero = SC.nextLine();

        System.out.println("Digite o ano de laçamento do filme: ");
        int anoLancamento = SC.nextInt();

        Filme filme = new Filme(titulo, genero, anoLancamento);

        FilmeDAO dao = new FilmeDAO();

        dao.cadastrarFilme(filme);
    }

    public static void alugarFilme(){

        ClienteDAO clientedao = new ClienteDAO();
        List<Cliente> clientes = clientedao.listarClientes();

        for(Cliente cliente: clientes){
            System.out.println("Id: " + cliente.getId() + " Nome: " + cliente.getNome() + " Email: " + cliente.getEmail());
        }

        System.out.println("Digite o id do cliente que irá fazer a locação: ");
        int clienteId = SC.nextInt();
        SC.nextLine();

        FilmeDAO filmedao = new FilmeDAO();

        List<Filme> filmes = filmedao.listarFilmes();

        for(Filme filme: filmes) {
            System.out.println("Id " + filme.getId() + " Titulo: " + filme.getTitulo() + " Gênero: " + filme.getGenero());
        }

        System.out.println("Digite o id do filme que será alugado: ");
        int filmeId = SC.nextInt();
        SC.nextLine();

        LocalDate data = LocalDate.now();

        Aluguel aluguel = new Aluguel(clienteId, filmeId, data, null);

        AluguelDAO alugueldao = new AluguelDAO();

        alugueldao.cadastrarAluguel(aluguel);
    }

    public static void devolverFilme(){

        AluguelDAO aluguelDAO = new AluguelDAO();

        List<AluguelDevolucao> devolucoes = aluguelDAO.listarAlugueisDevolucoes();

        for(AluguelDevolucao devolucao : devolucoes){
            System.out.println("==================================================");
            System.out.println("Id Aluguel: " + devolucao.getId() + "\n Título Filme: " + devolucao.getTituloFilme() + "\n Cliente: " + devolucao.getClienteNome() + "\n Data Aluguel: " + devolucao.getAluguel());
            System.out.println("==================================================");
        }

        System.out.println("Digite o id do Aluguel que deseja devolver: ");
        int idAluguel = SC.nextInt();
        SC.nextLine();

        aluguelDAO.registroDevolucao(idAluguel);
    }

    public static void listarClientes(){

        ClienteDAO clienteDAO = new ClienteDAO();

        List<Cliente> clientes = ClienteDAO.listarClientes();

        for (Cliente cliente : clientes){
            System.out.println(" Id Cliente: " + cliente.getId() + "\n Nome Cliente: " + cliente.getNome() + "\n Email Cliente: " + cliente.getEmail());
            
        }
    }

    public static void listarFilmes(){

        FilmeDAO filmeDAO = new FilmeDAO();

        List<Filme> filmes = FilmeDAO.listarFilmes();

        for (Filme filme : filmes){
            System.out.println(" Id Filme: " + filme.getId() + "\n Título Filme: " + filme.getTitulo() + "\n Gênero Filme: " + filme.getGenero() + "\n Ano de Lançamento: " + filme.getAnoLancamento());
        }
    }

    public static void listarTodosAlugueis(){

    }

    public static void alugueisPendentes(){

    }
}