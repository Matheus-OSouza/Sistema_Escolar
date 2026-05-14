package org.example;

import daoImplements.AlunoDAOImplements;
import daoImplements.TurmaDAOImplements;
import database.SQLConn;
import model.Aluno;
import model.Turma;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        SQLConn.testConnection();


        AlunoDAOImplements alunoDaoMethods = new AlunoDAOImplements();
        TurmaDAOImplements turmaDaoMethods = new TurmaDAOImplements();

        Scanner sc = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("===== MENU =====");
            System.out.println("1. cadastrar Aluno");
            System.out.println("2. Atualizar Aluno");
            System.out.println("3. Excluir Aluno");
            System.out.println("4. Listar Aluno");
            System.out.println("5. Procurar por Id");
            System.out.println("6. Listar Turmas e Alunos");
            System.out.println("0. Sair do programa");

            opcao = sc.nextInt();
            sc.nextLine();


            switch (opcao) {
                case 1:
                    System.out.println("CADASTRO DE ALUNO");

                    System.out.println("Nome aluno: ");
                    String nome = sc.nextLine();

                    System.out.println("CPF: ");
                    String cpf = sc.nextLine();

                    System.out.println("Email: ");
                    String email = sc.nextLine();

                    System.out.println("Data de nascimento: ");
                    LocalDate data_nasc;
                    try {
                        data_nasc = LocalDate.parse(sc.nextLine());
                    } catch (Exception e) {
                        throw new RuntimeException("Erro. tente: aaaa-mm-dd" + e);
                    }

                    System.out.println("Telefone: ");
                    String telefone = sc.nextLine();
                    Aluno alunoNovo = new Aluno(nome, cpf, email, data_nasc, telefone);
                    alunoDaoMethods.salvar(alunoNovo);

                    break;
                case 2:
                    System.out.println("ATUALIZAR ALUNO");

                    for (Aluno listaAluno : alunoDaoMethods.listarTodosAlunos()) {
                        System.out.println(listaAluno);
                    }

                    int alunoId = sc.nextInt();

                    Optional<Aluno> alunoEncontrado = alunoDaoMethods.bucarPorId(alunoId);

                    if (alunoEncontrado.isPresent()) {
                        System.out.println("Novo nome: ");
                        String novoNome = sc.nextLine();
                        alunoEncontrado.get().setNome(novoNome);

                        System.out.println("Novo Email: ");
                        String novoEmail = sc.nextLine();

                        System.out.println("Novo telefone:");
                        String novoTelefone = sc.nextLine();

                        System.out.println("Aluno encontrado com sucesso!");
                    }
                    break;
                case 3:
                    System.out.println("EXCLUIR ALUNO");
                    for (Aluno listaAluno : alunoDaoMethods.listarTodosAlunos()) {
                        System.out.println(listaAluno);
                    }

                    System.out.println("Qual id você deseja excluir? ");
                    int id = sc.nextInt();

                    alunoDaoMethods.excluirAluno(id);

                    break;
                case 4:
                    System.out.println("LISTAR ALUNO");
                    List<Aluno>  todosAlunos = alunoDaoMethods.listarTodosAlunos();

                    if (todosAlunos.isEmpty())
                    {
                        System.out.println("Nenhum Aluno encontrado");
                    } else {

                        for (Aluno aluno : todosAlunos) {
                            System.out.println(aluno);
                        }
                    }
                    break;
                case 5:
                    System.out.println("Procurar um aluno pelo seu ID");
                    int idBusca = sc.nextInt();

                    Optional<Aluno> alunoEncontrado2 = alunoDaoMethods.bucarPorId(idBusca);

                    if (alunoEncontrado2.isPresent()) {
                        System.out.println(alunoEncontrado2);
                    } else {
                        System.out.println("Nenhum aluno encontrado!");
                        break;
                    }
                case 6:
                    System.out.println("Listar turmas");

                    List<Turma> todasTurmas = turmaDaoMethods.listarTodasTurmas();

                    if (todasTurmas.isEmpty()) {
                        System.out.println("Nenhuma turma encontrada");
                    } else {
                        for (Turma turma : todasTurmas) {
                            System.out.println(turma);
                        }
                    }

                    System.out.println("Informe o id da turma para visualizar os alunos:");
                    int idInformado = sc.nextInt();

                    List<Aluno> alunosTurmaEncontrada = turmaDaoMethods.listarAlunosPorTurmaID(idInformado);

                    if (alunosTurmaEncontrada.isEmpty()) {
                        System.out.println("Nenhum aluno encontrado nesta turma!");
                    } else {
                        System.out.println("Alunos matriculados: ");
                        for (Aluno aluno : alunosTurmaEncontrada) {
                            System.out.println(aluno);
                        }
                    }

                    break;
                case 0:
                    System.out.println("SAINDO DO PROGRAMA");
            }
        } while (opcao != 0);

    }

    }


