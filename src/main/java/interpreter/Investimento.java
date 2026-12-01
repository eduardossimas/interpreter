package interpreter;

public class Investimento {
    private double valorAplicado;
    private double rendimento;

    public double getValorAplicado() {
        return valorAplicado;
    }

    public void setValorAplicado(double valorAplicado) {
        this.valorAplicado = valorAplicado;
    }

    public double getRendimento() {
        return rendimento;
    }

    public void setRendimento(double rendimento) {
        this.rendimento = rendimento;
    }

    public double calcularRetorno() {
        return Corretora.calcularRetorno(this.valorAplicado, this.rendimento);
    }
}
