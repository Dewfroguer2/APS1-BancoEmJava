package cartão;

import java.time.LocalDate;

public class Cartao {
    private String NumeroCartao;
    private String Tipo;
    private String Status;
    private LocalDate Validade;

    public void criaCartao(String numeroCartao, String tipo, String status, LocalDate validade){
        NumeroCartao = numeroCartao;
        Tipo = tipo;
        Status = status;
        Validade = validade;
    }

    public String getNumeroCartao() {
        return NumeroCartao;
    }

    public void setNumeroCartao(String numeroCartao) {
        NumeroCartao = numeroCartao;
    }

    public String getStatus() {
            return Status;

    }

    public void setStatus(String status) {
        Status = status;
    }

    public String getTipo() {
        return Tipo;
    }

    public void setTipo(String tipo) {
        Tipo = tipo;
    }

    public LocalDate getValidade() {
        return Validade;
    }

    public void setValidade(LocalDate validade) {
        Validade = validade;
    }

    public Boolean isExpire(){
        if (Validade.isAfter(LocalDate.now())) {
            return true;
        }
        Status = "Expirado";
        return false;
    }

    public Boolean cancelaCartao(String cancelar){
        if (cancelar.equals("Sim")) {
            Status = "Cancelado";
            return true;
        }
        return false;
    }
}
