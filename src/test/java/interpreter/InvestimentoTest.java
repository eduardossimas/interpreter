package interpreter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InvestimentoTest {

    @Test
    void deveCalcularExpressaoComFormula() {
        Investimento investimento = new Investimento();
        investimento.setValorAplicado(100.0);
        investimento.setRendimento(50.0);

        assertEquals(250.0, investimento.calcularRetorno());
    }

}
