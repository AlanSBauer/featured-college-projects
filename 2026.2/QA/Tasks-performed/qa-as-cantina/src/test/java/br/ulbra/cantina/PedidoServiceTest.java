package br.ulbra.cantina;

import br.ulbra.cantina.modelo.Pedido;
import br.ulbra.cantina.modelo.Produto;
import br.ulbra.cantina.repositorio.RepositorioCantina;
import br.ulbra.cantina.servico.PedidoService;
import br.ulbra.cantina.servico.RegraException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

public class PedidoServiceTest {
    @Test
    @DisplayName("Testar quantidade zero")
    public void testarQuantidadeZero() {
        RepositorioCantina repositorioCantina = mock(RepositorioCantina.class);
        PedidoService pedidoService = new PedidoService(repositorioCantina);

        RegraException exception =
                assertThrows(
                        RegraException.class,
                        () -> pedidoService.criar(1, 0));

        verifyNoInteractions(repositorioCantina);
        assertEquals(400, exception.getStatus());
    }

    @Test
    @DisplayName("Teste para verificar produto inexistente")
    public void testarProdutoInexistente() {
        RepositorioCantina repositorioCantina = mock(RepositorioCantina.class);
        PedidoService pedidoService = new PedidoService(repositorioCantina);

        when(repositorioCantina.buscarProduto(999)).thenReturn(null);
        RegraException exception =
                assertThrows(RegraException.class,
                        () -> pedidoService.criar(999, 1));
        assertEquals(404, exception.getStatus());

        verify(repositorioCantina, never()).atualizarEstoque(anyLong(),anyInt());
        verify(repositorioCantina, never()).salvarPedido(anyLong(), anyInt(), anyDouble(), anyDouble(), anyDouble());
    }

    @Test
    @DisplayName("Testar compra valida com mock")
    public void testarCompraValida() {

        RepositorioCantina repositorioCantina = mock(RepositorioCantina.class);
        PedidoService pedidoService = new PedidoService(repositorioCantina);

        Produto produto = new Produto(2, "Produto teste", 20.00, 5);
        Pedido pedido = new Pedido(1, 2, 3, 60.00, 6.00, 54.00);

        when(repositorioCantina.buscarProduto(2)).thenReturn(produto);

        when(repositorioCantina.salvarPedido(2, 3, 60.00, 6.00, 54.00))
                .thenReturn(pedido);


        Pedido resultado = pedidoService.criar(2, 3);


        assertNotNull(resultado);
        assertEquals(60.00, resultado.getSubtotal(), 0.001);
        assertEquals(6.00, resultado.getDesconto(), 0.001);
        assertEquals(54.00, resultado.getTotal(), 0.001);

        verify(repositorioCantina, times(1))
                .salvarPedido(2, 3, 60.00, 6.00, 54.00);

        verify(repositorioCantina, times(1))
                .atualizarEstoque(2, 2);
    }
}
