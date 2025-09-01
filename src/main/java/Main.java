import Clientes.Clientes;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Clientes> clientes = new ArrayList();

        Clientes cliente1 = new Clientes();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate data1 = LocalDate.parse("04-04-2002", formato);
        cliente1.cadastrarCliente("Wesley Lima", "17880590618", data1,11110.51f);clientes.add(cliente1);

        Clientes cliente2 = new Clientes();
        LocalDate data2 = LocalDate.parse("09-08-2001", formato);
        cliente2.cadastrarCliente("Dewfroguer  ", "42655446434",data2, 199010.51f);
        clientes.add(cliente2);

        String agencia1 = "165-64";
        String numero1 = "2623";
        float saldo1 = 5268.44f;
        float limite1= 1000.05f;
        clientes.get(0).criaContaCorrente(agencia1, numero1, saldo1, limite1);

        String agencia2 = "155-74";
        String numero2 = "6553";
        float saldo2 = 568.44f;
        float limite2= 1000.05f;
        clientes.get(1).criaContaCorrente(agencia2, numero2, saldo2, limite2);

        boolean continuar = true;
        String str = """
                1 - Sacar saldo na conta. \n
                2 - Depositar conta.\n
                3 - Emitir novo cartão.\n
                4 - Listar movimentações da conta.\n
                5 - Sair.\n
                Resposta:  
                """;

        String str2 = """
                 1 - Cadastrar cliente e conta.\n
                 2 - Listar clientes e listar contas.\n
                 3 - Sair.\n
                 Resposta:  
                """;
        while (continuar) {
            String interacao = System.console().readLine(str2);
                if (interacao.equals("1")) {
                    boolean t1 = true, t2 = true, t3 = true, t4 = true;
                    String cpf = "";
                    String nome = "";
                    LocalDate data = LocalDate.now();
                    Float salario = 5454f;
                    while (t1 || t2 || t3 || t4) {

                        // CPF
                        if (t1) {
                            cpf = System.console().readLine("Digite o CPF (Sem . ou -): ");
                            if (cpf == null && cpf.length() != 11) {
                                System.out.println("CPF inválido! Precisa ter 11 dígitos");
                            } else {
                                t1 = false;
                            }
                        }

                        // Nome
                        if (t2) {
                            nome = System.console().readLine("Digite o nome: ");
                            if (nome == null || nome.isBlank()) {
                                System.out.println("Nome inválido!");
                            } else {
                                t2 = false;
                            }
                        }

                        // Data de Nascimento
                        if (t3) {
                            String dataN = System.console().readLine("Digite a data de nascimento (dd-MM-yyyy): ");
                            try {
                                data = LocalDate.parse(dataN, formato);
                                if (data.isAfter(LocalDate.now())) {
                                    System.out.println("Digite uma data Válida");
                                } else {
                                    t3 = false;
                                }

                            } catch (DateTimeParseException e) {
                                System.out.println("Formato de data inválido!");
                            }
                        }

                        // Salario
                        if (t4) {
                            try {
                                salario = Float.parseFloat(System.console().readLine("Digite o salário(xxxx.xx): "));
                                t4 = false;
                            } catch (NumberFormatException e) {
                                System.out.println("Salário inválido!");

                            }
                        }
                        if (!(t1 || t2 || t3 || t4)){
                            Clientes cliente = new Clientes();
                            cliente.cadastrarCliente(nome, cpf, data, salario);
                            clientes.add(cliente);
                            System.out.println("\nCliente cadastrado! Agora Cadastre a Conta Corrente.\n");
                        }
                    }
                    t1 = true; t2 = true;
                    String agencia = "";
                    String numero = "";
                    Float limite = 1f;
                    while (t1 || t2) {
                        if (t1) {
                            agencia = System.console().readLine("Digite a agencia: ");
                            numero = System.console().readLine("Digite o número da conta: ");
                            for (int i =0; i < clientes.size() -1; i++) {
                                if (clientes.get(i).Conta.getNumero().equals(numero)){
                                    System.out.println("Já existe uma conta com esse número");
                                } else { t1 = false;}
                            }
                        }
                        if (t2){
                            try {
                                limite = Float.parseFloat(System.console().readLine("Digite o limite da conta: "));
                                t2 = false;
                            } catch (NumberFormatException e) {
                                System.out.println("Digite um limite válido.");
                            }
                        }

                        if (!(t1 || t2)) {
                            clientes.getLast().criaContaCorrente(agencia, numero, 0f, limite);
                            System.out.println("\n Conta corrente criada com sucesso! \n");
                        }
                    }
                } else
                    if (interacao.equals("2")) {

                        int i = 1;
                    for (Clientes cli: clientes) {
                        String descricao = "cliente " + i + ":\n" +
                                "  Nome: " + cli.getNome() + "\n" +
                                "  Agência " + cli.Conta.getAgencia() + "\n" +
                                "  Número da Conta: " + cli.Conta.getNumero() + "\n" +
                                "-------------------------------------";
                        System.out.println(descricao);
                        i++;
                    }

                        String conta = System.console().readLine("1 - Deseja entrar em alguma conta? Digite o número da conta:\n" +
                                "2 - Digite (sair) para voltar.\n" +
                                "Resposta: ");
                        if (conta.equals("sair") || conta.equals("Sair")) {

                        } else {
                            Integer cont = Integer.parseInt(conta);
                            Clientes cliente = clientes.get(cont-12);
                            while (true) {
                            String descricao = "\ncliente " + i + ":\n" +
                                    "  Nome: " + cliente.getNome() + "\n" +
                                    "  Agência " + cliente.Conta.getAgencia() + "\n" +
                                    "  Número da Conta: " + cliente.Conta.getNumero() + "\n" +
                                    "-------------------------------------";
                            System.out.println(descricao);

                            String tarefa = System.console().readLine(str);

                            if (tarefa.equals("1")) {
                                Boolean verSaq = true;
                                while (verSaq) {
                                    try {
                                        String cpf = System.console().readLine("Comfirme o CPF");
                                        if (cliente.getCPF().equals(cpf)) {
                                            Float saque = Float.parseFloat(System.console().readLine("Digite o valor: "));
                                            cliente.Conta.saque(saque);
                                            verSaq = false;
                                        } else {
                                            String ver = System.console().readLine("CPF invalido!\n" +
                                                    "1 - Tentar novamente\n" +
                                                    "2 - Voltar\n.");
                                            if (ver.equals("2")) {
                                                verSaq = false;
                                            }
                                        }
                                    } catch (NumberFormatException e) {
                                        System.out.println("Digite um valor valido!");
                                    }
                                }
                            } else if (tarefa.equals("2")) {
                                Boolean verDep = true;
                                while (verDep) {
                                    try {
                                        String cpf = System.console().readLine("Comfirme o CPF");
                                        if (cliente.getCPF().equals(cpf)) {
                                            Float deposito = Float.parseFloat(System.console().readLine("Digite o valor: "));
                                            cliente.Conta.deposito(deposito);
                                            verDep = false;
                                        } else {
                                            String ver = System.console().readLine("CPF invalido!\n" +
                                                    "1 - Tentar novamente\n" +
                                                    "2 - Voltar\n.");
                                            if (ver.equals("2")) {
                                                verDep = false;
                                            }
                                        }

                                    } catch (NumberFormatException e) {
                                        System.out.println("Digite um valor valido!");
                                    }
                                }
                            } else if (tarefa.equals("3")) {
                                String numero = System.console().readLine("Digite o número do cartão: ");
                                String tipo = System.console().readLine("Digite o tipo de cartão: ");
                                Boolean verData = true;
                                while (verData) {
                                    try {
                                        String dataS = System.console().readLine("Digite a data de validade (dd-MM-yyyy): ");
                                        LocalDate data = LocalDate.parse(dataS, formato);
                                        if (data.isAfter(LocalDate.now())) {
                                            verData = false;
                                            cliente.Conta.criaCartao(numero, tipo, "ATIVO", data);

                                        } else {
                                            System.out.println("Digite um data valida");
                                        }
                                    } catch (DateTimeParseException e) {
                                        System.out.println("Digite um formato valido.");
                                    }
                                }
                                System.out.println("Cartão Criado!");
                            } else if (tarefa.equals("4")) {
                                cliente.Conta.listarMovimento();

                            }
                        }
                        }

                } else
                    if (interacao.equals("3")) { continuar = false;}





        }

    }
}