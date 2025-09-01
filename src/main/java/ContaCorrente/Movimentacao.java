package ContaCorrente;

import java.time.LocalDate;

public class Movimentacao {
    // valor tipo data
    private String Tipo;
    private Float Valor;
    private LocalDate Data;

    public String getTipo() {
        return Tipo;
    }

    public Float getValor() {
        return Valor;
    }

    public LocalDate getData() {
        return Data;
    }
}
