package br.ulbra.cantina;

import br.ulbra.cantina.servico.CalculadoraPreco;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraPrecoTest {
    @DisplayName("Testar fronteira do desconto")
    @ParameterizedTest
    @CsvSource({
            "49.99, 49.99",
            "50.00, 45.00",
            "50.01, 45.01",
            "100.00, 90.00"
    })
    public void testarDesconto(double subtotal, double esperado) {
        CalculadoraPreco calculadoraPreco = new CalculadoraPreco();
        double valor = calculadoraPreco.calcularTotal(subtotal);
        assertEquals(esperado, valor, 0.001);
    }
}
