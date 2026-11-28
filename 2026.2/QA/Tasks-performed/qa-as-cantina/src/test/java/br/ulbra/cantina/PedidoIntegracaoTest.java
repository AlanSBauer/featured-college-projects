package br.ulbra.cantina;

import br.ulbra.cantina.modelo.Pedido;
import br.ulbra.cantina.repositorio.RepositorioEmMemoria;
import br.ulbra.cantina.servico.PedidoService;
import br.ulbra.cantina.servico.RegraException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PedidoIntegracaoTest {

    @Test
    @DisplayName("Testar compra e baixa de estoque")
    public void testarCompraValida() {
        RepositorioEmMemoria repositorio = new RepositorioEmMemoria();
        PedidoService pedidoService = new PedidoService(repositorio);

        Pedido pedido = pedidoService.criar(1, 2);

        assertNotNull(pedido);
        assertEquals(20.00, pedido.getTotal(), 0.001);
        assertEquals(8, repositorio.buscarProduto(1).getEstoque());
        assertEquals(1, repositorio.contarPedidos());

        Pedido pedidoSalvo = repositorio.buscarPedido(pedido.getId());

        assertNotNull(pedidoSalvo);
        assertEquals(pedido.getId(), pedidoSalvo.getId());
    }

    @Test
    @DisplayName("Testar recusa por estoque insuficiente")
    public void testarEstoqueInsuficiente() {
        RepositorioEmMemoria repositorio = new RepositorioEmMemoria();
        PedidoService pedidoService = new PedidoService(repositorio);

        RegraException exception = assertThrows(
                RegraException.class,
                () -> pedidoService.criar(3, 3));

        assertEquals(409, exception.getStatus());
        assertEquals(2, repositorio.buscarProduto(3).getEstoque());
        assertEquals(0, repositorio.contarPedidos());
    }
}