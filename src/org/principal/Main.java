package org.principal;
import org.model.*;

public class Main {
    public static void main(String[] args) {
        //Exercicio 1
        Aluno aluno1 = new Aluno();
        aluno1.imprimirInformacoes();
        System.out.println("Média: " + aluno1.calcularMedia());
        System.out.println("Aprovado? " + aluno1.verificarNotaAprovacao(6));

        System.out.println("------------------------");

        Aluno aluno2 = new Aluno("Maria", 7.5, 8.0, 6.5, 9.0);
        aluno2.imprimirInformacoes();
        System.out.println("Média: " + aluno2.calcularMedia());
        System.out.println("Aprovado? " + aluno2.verificarNotaAprovacao(6));

        System.out.println("========================");

        //Exercicio 2
        String[] listaAlunos = {"João", aluno2.getNome(), "Pedro", null, "Ana"};
        Turma turma1 = new Turma("3ºA", listaAlunos);

        turma1.imprimirTurma();
        System.out.println("Quantidade de alunos: " + turma1.quantidadeAlunos());
        System.out.println("Buscar Pedro: " + turma1.buscarAluno("Pedro"));
        System.out.println("Buscar Carlos: " + turma1.buscarAluno("Carlos"));


        //Exercicio 3
        Biblioteca b1 = new Biblioteca();
        System.out.println("=== Biblioteca (sem parâmetros) ===");
        b1.imprimirLivros();
        System.out.println("Quantidade de livros: " + b1.contarLivrosDisponiveis());
        System.out.println("Livro disponível? " + b1.verificarDisponibilidade("Dom Quixote"));

        System.out.println("-------------------------");


        String[] livros = {"Dom Quixote", "O Senhor dos Anéis", "Harry Potter", null, "O Pequeno Príncipe"};
        Biblioteca b2 = new Biblioteca("Biblioteca Central", livros);

        System.out.println("=== Biblioteca (com parâmetros) ===");
        b2.imprimirLivros();
        System.out.println("Quantidade de livros: " + b2.contarLivrosDisponiveis());
        System.out.println("Livro 'Harry Potter' disponível? " + b2.verificarDisponibilidade("Harry Potter"));
        System.out.println("Livro 'Percy Jackson' disponível? " + b2.verificarDisponibilidade("Percy Jackson"));


        //Exercicio 4
        Empresa e1 = new Empresa();
        System.out.println("=== Empresa (sem parâmetros) ===");
        e1.imprimirFuncionarios();
        System.out.println("Quantidade de funcionários: " + e1.contarFuncionarios());
        System.out.println("Funcionário João cadastrado? " + e1.verificarFuncionario("João"));

        System.out.println("-------------------------");


        String[] funcionarios = {"João", "Maria", "Pedro", "Ana", null, "Carlos", null, "Paula"};
        Empresa e2 = new Empresa("Tech Solutions", funcionarios);

        System.out.println("=== Empresa (com parâmetros) ===");
        e2.imprimirFuncionarios();
        System.out.println("Quantidade de funcionários: " + e2.contarFuncionarios());
        System.out.println("Funcionário Pedro cadastrado? " + e2.verificarFuncionario("Pedro"));
        System.out.println("Funcionário Júlia cadastrado? " + e2.verificarFuncionario("Júlia"));


        //Exercicio 5

        Estoque et1 = new Estoque();
        System.out.println("=== Estoque (sem parâmetros) ===");
        et1.imprimirEstoque();
        System.out.println("Total em estoque: " + et1.calcularTotalEstoque());
        System.out.println("Algum lote com mais de 50 itens? " + et1.verificarDisponibilidade(50));

        System.out.println("-------------------------");


        Estoque et2 = new Estoque("Camiseta", 30, 60, 10, 90, 15);
        System.out.println("=== Estoque (com parâmetros) ===");
        et2.imprimirEstoque();
        System.out.println("Total em estoque: " + et2.calcularTotalEstoque());
        System.out.println("Algum lote com mais de 50 itens? " + et2.verificarDisponibilidade(50));


    }
}


