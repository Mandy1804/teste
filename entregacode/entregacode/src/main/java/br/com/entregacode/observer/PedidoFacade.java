package br.com.entregacode.observer;

import br.com.entregacode.factory.CategoriaPedido;
import br.com.entregacode.model.Pedido;
import br.com.entregacode.strategy.CalculadoraDePrazo;
import br.com.entregacode.strategy.NivelEntrega;
import br.com.entregacode.strategy.PrazoStrategyFactory;

import java.time.LocalDateTime;

public class PedidoFacade {

    private final PedidoEventPublisher publisher;

    public PedidoFacade(PedidoEventPublisher publisher) {
        this.publisher = publisher;
    }

    public void salvarPedido(Pedido pedido, NivelEntrega nivel, CategoriaPedido categoria) throws Exception {
        CalculadoraDePrazo estrategia = PrazoStrategyFactory.criar(nivel);
        LocalDateTime prazo           = estrategia.calcularPrazo(LocalDateTime.now());

        PedidoSalvoEvento evento = new PedidoSalvoEvento(
                pedido.getNumeroPedido(),
                pedido.getEmailCliente(),
                pedido.getTitulo(),
                categoria.getNome(),
                nivel,
                prazo
        );

        publisher.publicarPedidoSalvo(evento);
    }
}
