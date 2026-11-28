package br.ulbra.cantina;

import br.ulbra.cantina.apoio.BaseUiTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import static org.junit.jupiter.api.Assertions.*;

public class PedidoSeleniumTest extends BaseUiTest {

    @Test
    @DisplayName("Testar compra valida pela tela")
    public void testarCompraValida() {
        Select produto = new Select(espera.until(
                ExpectedConditions.elementToBeClickable(By.id("produto"))));

        produto.selectByValue("2");

        navegador.findElement(By.id("quantidade")).clear();
        navegador.findElement(By.id("quantidade")).sendKeys("3");

        espera.until(ExpectedConditions.elementToBeClickable(
                By.id("btn-pedir"))).click();

        String mensagem = espera.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("mensagem-sucesso"))).getText();

        assertEquals("Pedido criado com sucesso.", mensagem);
        assertEquals("60,00", navegador.findElement(By.id("subtotal")).getText());
        assertEquals("6,00", navegador.findElement(By.id("desconto")).getText());
        assertEquals("54,00", navegador.findElement(By.id("total")).getText());

        espera.until(ExpectedConditions.textToBe(
                By.id("estoque"), "2"));

        assertEquals("2", navegador.findElement(By.id("estoque")).getText());
    }

    @Test
    @DisplayName("Testar estoque insuficiente pela tela")
    public void testarEstoqueInsuficiente() {
        Select produto = new Select(espera.until(
                ExpectedConditions.elementToBeClickable(By.id("produto"))));

        produto.selectByValue("3");

        navegador.findElement(By.id("quantidade")).clear();
        navegador.findElement(By.id("quantidade")).sendKeys("3");

        espera.until(ExpectedConditions.elementToBeClickable(
                By.id("btn-pedir"))).click();

        String mensagem = espera.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("erro"))).getText();

        assertEquals("Estoque insuficiente.", mensagem);
        assertFalse(navegador.findElement(By.id("resultado")).isDisplayed());
        assertEquals("2", navegador.findElement(By.id("estoque")).getText());
    }
}