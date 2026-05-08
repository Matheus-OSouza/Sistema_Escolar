package org.example;

import daoImplements.AlunoDAOImplements;
import database.SQLConn;
import model.Aluno;

import java.util.List;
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

        Scanner sc = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("===== MENU =====");
            System.out.println("1. cadastrar Aluno");
            System.out.println("2. Atualizar Aluno");
            System.out.println("3. Excluir Aluno");
            System.out.println("4. Listar Aluno");
            System.out.println("0. Sair do programa");

            opcao = sc.nextInt();
            sc.nextLine();


            switch (opcao) {
                case 1:
                    System.out.println("CADASTRO DE ALUNO");
                    break;
                case 2:
                    System.out.println("ATUALIZAR ALUNO");
                    break;
                case 3:
                    System.out.println("EXCLUIR ALUNO");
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
                case 0:
                    System.out.println("SAINDO DO PROGRAMA");
            }
        } while (opcao != 0);

    }

    }


