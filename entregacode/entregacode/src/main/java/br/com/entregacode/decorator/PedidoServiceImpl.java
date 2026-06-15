package br.com.entregacode.decorator;

import br.com.entregacode.model.Pedido;

import java.util.ArrayList;
import java.util.List;

public class PedidoServiceImpl implements ServicoDePedido {

    private final List<Pedido> pedidosSalvos = new ArrayList<>();

    @Override
    public String salvar(Pedido pedido) {
        pedidosSalvos.add(pedido);
        return "Pedido #" + pedido.getNumeroPedido() + " salvo com sucesso";
    }

    public List<Pedido> getPedidosSalvos() {
        return pedidosSalvos;
    }
}
