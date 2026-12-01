package padroescomportamentais.interpreter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ResidenciaTest {

    @Test
    void deveCalcularContaComFormula() {
        Residencia residencia = new Residencia();
        residencia.setConsumo(200.0);

        assertEquals(175.0, residencia.calcularConta());
    }

    @Test
    void deveCobrarSoTaxaFixaSemConsumo() {
        Residencia residencia = new Residencia();
        residencia.setConsumo(0.0);

        assertEquals(15.0, residencia.calcularConta());
    }

}
