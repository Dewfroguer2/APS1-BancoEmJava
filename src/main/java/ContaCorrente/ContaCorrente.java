package ContaCorrente;

import Clientes.Clientes;
import cartão.Cartao;

import java.time.LocalDate;
import java.util.ArrayList;

public class ContaCorrente {
    // agencia numero saldo limite
    private String Agencia;
    private String Numero;
    private  Float Saldo;
    private  Float Limite;
    private ArrayList<Cartao> Cartoes = new ArrayList<>();
    private  ArrayList<Movimentacao> movimentacaos = new ArrayList<>();

    public void criaConta(String agencia, String numero, float saldo, float limite) {
        Agencia = agencia;
        Numero = numero;
        Saldo = saldo;
        Limite = limite;
    }

    public void criaCartao(String numeroCartao, String tipo, String status, LocalDate validade) {
        Cartao cartao = new Cartao();
        cartao.criaCartao(numeroCartao, tipo, status, validade);
        Cartoes.add(cartao);
    }

    public String cancelarCartao(int index){
        if  (index < Cartoes.size()) {
            String confirmacao = System.console().readLine("Tem certeza que deseja cancelar o cartão " + index + "Número " + Cartoes.get(index).getNumeroCartao() + "? (Sim/Não");
            if (Cartoes.get(index).cancelaCartao(confirmacao)) {
                Cartoes.remove(index);
                return  "Cartão remocido com sucesso";
            }
            return "Cartão não sera cancelado";
        }
        return "Cartão não encontrado";
    }

    public String getNumero() { return Numero; }

    public void setNumero(String numero) { Numero = numero; }

    public String getAgencia() { return Agencia; }

    public void setAgencia(String agencia) { Agencia = agencia; }

    public Float getLimite() { return Limite; }

    public Float getSaldo() { return Saldo; }

    public void saque(float valor){
        if (valor >= Saldo) {
            Saldo -= valor;
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    public void deposito(Float valor) {
        Saldo += valor;
    }

    public void listarMovimento(){

    }
    public ArrayList<String> listaCartoes() {
        ArrayList<String> cartaoLista = new ArrayList<>();
        int i = 1;
        for (Cartao car : Cartoes) {
            String descricao = "Cartão " + i + ":\n" +
                    "  Número do cartão: " + car.getNumeroCartao() + "\n" +
                    "  Tipo: " + car.getTipo() + "\n" +
                    "  Validade: " + car.getValidade() + "\n" +
                    "  Status: " + car.getStatus();

            cartaoLista.add(descricao);
            i++;
        }
        return cartaoLista;
    }

}
