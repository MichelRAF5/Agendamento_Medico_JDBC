package applications;

import entities.Clinica;
import entities.Medico;
import entities.Paciente;
import entities.enums.Sistema;
import entities.enums.Verificacao;
import jdbc.Delete;
import jdbc.Inserts;

import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {
    Scanner sc = new Scanner(System.in);
    Clinica clinica = new Clinica();

    // Construtor para adicionar SQLException na classe
    public Menu() throws SQLException {
    }

    // Menu para iniciar login ou sair do sistema
    public void menuInicial() throws SQLException {
        char resp;

        do {
            System.out.println(
                    "========================================="+
                            "\nDigite a opção que deseja"+
                            "\n1- Marcar consulta" +
                            "\n2- Cadastrar / Retirar paciente" +
                            "\n3- Cadastrar / Retirar médico" +
                            "\n4- Sair"+
                            "\n========================================="
            );
            resp= sc.next().charAt(0);

            if (resp=='1') {
                login();
            }
            else if (resp=='2') {
                cadastrarRetirarPaciente();
            }
            else if (resp=='3') {
                cadastrarRetirarMedico();
            }
            else if (resp=='4') {
                System.out.println(Sistema.FECHANDO);
            }
            else
                System.out.println(Sistema.RESPOSTA_INVALIDA);

        } while (resp!='4');
    }

    // Menu de cadastro e remoção de pacientes no banco de dados
    public void cadastrarRetirarPaciente() throws SQLException {
        Inserts insert= new Inserts();
        Delete delete= new Delete();

        char resp;
        do {
            System.out.println(
                    "=========================================" +
                            "\nDigite a opção que deseja" +
                            "\n1- Cadastrar paciente" +
                            "\n2- Retirar cadastro de paciente" +
                            "\n3- Voltar" +
                            "\n========================================="
            );
            resp = sc.next().charAt(0);

            if (resp == '1') {
                System.out.println("Cadastro de pacientes");
                System.out.println("Digite o CPF do paciente (apenas numeros):");
                sc.nextLine(); // Limpar buffer
                String cpf= sc.nextLine();
                System.out.println("Digite o primeiro nome do paciente:");
                String nome= sc.nextLine();
                System.out.println("Digite os sobrenomes do paciente:");
                String sobrenomes= sc.nextLine();

                if (insert.adicionarPaciente(cpf, nome, sobrenomes)){
                    System.out.println(Verificacao.PACIENTE_CADASTRADO);
                }
                else
                    System.out.println(Verificacao.PACIENTE_NAO_CADASTRADO);
            }
            else if (resp == '2') {
                System.out.println("Exclusão de pacientes");
                System.out.println("Digite o CPF do paciente:");
                sc.nextLine(); // Limpar buffer
                String cpf= sc.nextLine();
                System.out.println("Digite o primeiro nome do paciente:");
                String nome= sc.nextLine();
                System.out.println("Digite os sobrenomes do paciente:");
                String sobrenomes= sc.nextLine();

                if (delete.deletarPacientes(cpf, nome, sobrenomes)) {
                    System.out.println(Verificacao.PACIENTE_EXCLUIDO);
                }
                else
                    System.out.println(Verificacao.PACIENTE_NAO_EXCLUIDO);
            }
            else if (resp == '3') {
                System.out.println(Sistema.VOLTAR);
            }
            else
                System.out.println(Sistema.RESPOSTA_INVALIDA);

        }while (resp!='3');
    }

    // Menu de cadastro e remoção de medicos no banco de dados
    public void cadastrarRetirarMedico() throws SQLException {
        Inserts insert= new Inserts();
        Delete delete= new Delete();

        char resp;
        do {
            System.out.println(
                    "=========================================" +
                            "\nDigite a opção que deseja" +
                            "\n1- Cadastrar médico" +
                            "\n2- Retirar cadastro de médico" +
                            "\n3- Voltar" +
                            "\n========================================="
            );
            resp = sc.next().charAt(0);

            if (resp == '1') {
                System.out.println("Cadastro de médico:");
                System.out.println("Digite o primeiro nome do médico:");
                sc.nextLine(); // Limpar buffer
                String nome= sc.nextLine();
                System.out.println("Digite os sobrenomes do médico:");
                String sobrenomes= sc.nextLine();
                System.out.println("Digite a especialidade do médico:");
                String especialidade= sc.nextLine();

                if (insert.adicionarMedicos(nome, sobrenomes, especialidade)) {
                    System.out.println(Verificacao.MEDICO_CADASTRADO);
                }
                else
                    System.out.println(Verificacao.MEDICO_NAO_CADASTRADO);
            }
            else if (resp == '2') {
                System.out.println("Exclusão de médicos:");
                System.out.println("Digite o primeiro nome do médico:");
                sc.nextLine(); // Limpar buffer
                String nome= sc.nextLine();
                System.out.println("Digite os sobrenomes do médico:");
                String sobrenomes= sc.nextLine();
                System.out.println("Digite a especialidade do médico:");
                String especialidade= sc.nextLine();

                if (delete.deletarMedicos(nome, sobrenomes, especialidade)) {
                    System.out.println(Verificacao.MEDICO_EXCLUIDO);
                }
                else
                    System.out.println(Verificacao.MEDICO_NAO_EXCLUIDO);
            }
            else if (resp == '3') {
                System.out.println(Sistema.VOLTAR);
            }
            else
                System.out.println(Sistema.RESPOSTA_INVALIDA);

        }while (resp!='3');
    }

    // Menu que contem o processo completo de login
    public void login() throws SQLException {
        System.out.println("Digite seu CPF: ");
        sc.nextLine(); // Limpar buffer
        String cpf= sc.nextLine();
        System.out.println("Digite seu nome: ");
        String nome= sc.nextLine();
        System.out.println("Digite seus sobrenomes: ");
        String sobrenomes= sc.nextLine();

        if (!clinica.verificarCadastro(cpf, nome, sobrenomes)) {
            System.out.println(Verificacao.PACIENTE_NAO_ENCONTRADO);
            return;
        }

        System.out.println(Verificacao.PACIENTE_ENCONTRADO);
        menuMarcacao();
    }

    // Menu que contem o processo completo para marcar consultas e exibir a consulta marcada
    public void menuMarcacao() throws SQLException {
        System.out.println("Digite a especialidade do médico que deseja se consultar:");
        String especialidade= sc.nextLine();

        if (!clinica.verificarEspecialidade(especialidade)) {
            System.out.println(Verificacao.MEDICO_NAO_ENCONTRADO);
            return;
        }
        else {
            Medico medico = clinica.getMedicoAtual();
            System.out.println(
                    "=========================================\n" +
                            clinica.exibirHorarios() + "\n" +
                            "Digite o número correspondente ao horário você deseja marcar:"
            );


            try {
                int horario = sc.nextInt();
                System.out.println(clinica.agendarConsulta(horario - 1));
            } catch (ArrayIndexOutOfBoundsException | InputMismatchException e) {
                System.out.println(Sistema.RESPOSTA_INVALIDA);
            }
        }
    }
}