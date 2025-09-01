package Clientes;

import ContaCorrente.ContaCorrente;

import java.sql.DatabaseMetaData;
import java.text.DateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.stream.IntStream;

public class Clientes {
    private String CPF;
    private  String Nome;
    private LocalDate DataNascimento;
    private Float Salario;
    public ContaCorrente Conta;


    public void cadastrarCliente(String nome, String cpf, LocalDate data, Float salario){
        CPF = cpf;
        Nome = nome;
        DataNascimento = data;
        Salario = salario;
    }

    public void criaContaCorrente(String agencia, String numero, float saldo, float limite) {
        if (Conta == null) {
            Conta = new ContaCorrente();
            Conta.criaConta(agencia, numero, saldo, limite);
        } else {
            System.out.println("Já possui um conta corrente.");
        }
    }

    public String getCPF() { return CPF; }

    public void setCPF(String CPF) { this.CPF = CPF; }

    public LocalDate getDataNascimento() { return DataNascimento; }

    public void setDataNascimento(LocalDate dataNascimento) { DataNascimento = dataNascimento; }

    public String getNome() { return Nome; }

    public void setNome(String nome) { Nome = nome; }

    public Float getSalario() { return Salario; }

    public void setSalario(Float salario) { Salario = salario; }


}
