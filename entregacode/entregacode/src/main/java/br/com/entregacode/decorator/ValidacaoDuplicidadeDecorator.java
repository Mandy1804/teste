package br.com.entregacode.decorator;

import br.com.entregacode.model.Pedido;

import java.util.HashSet;
import java.util.Set;

public class ValidacaoDuplicidadeDecorator implements ServicoDePedido {

    private final ServicoDePedido servico;
    private final Set<Integer> numerosCadastrados = new HashSet<>();

    public ValidacaoDuplicidadeDecorator(ServicoDePedido servico) {
        this.servico = servico;
    }

    @Override
    public String salvar(Pedido pedido) {
        if (numerosCadastrados.contains(pedido.getNumeroPedido())) {
            throw new IllegalStateException(
                    "Pedido #" + pedido.getNumeroPedido() + " já existe no sistema");
        }
        numerosCadastrados.add(pedido.getNumeroPedido());
        return servico.salvar(pedido);
    }
}
