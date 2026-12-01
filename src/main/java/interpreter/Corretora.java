package interpreter;

public class Corretora {

    public static String formula = "valorAplicado * 2 + rendimento";

    public static double calcularRetorno(double valorAplicado, double rendimento) {
        String expressao;
        expressao = formula.replace("valorAplicado", Double.toString(valorAplicado));
        expressao = expressao.replace("rendimento", Double.toString(rendimento));
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas(expressao);
        return interpretador.interpretar();
    }
}
