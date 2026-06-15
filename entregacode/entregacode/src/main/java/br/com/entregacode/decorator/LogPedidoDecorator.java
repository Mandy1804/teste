package br.com.entregacode.decorator;

import br.com.entregacode.model.Pedido;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogPedidoDecorator implements ServicoDePedido {

    private final ServicoDePedido servico;
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public LogPedidoDecorator(ServicoDePedido servico) {
        this.servico = servico;
    }

    @Override
    public String salvar(Pedido pedido) {
        String agora = LocalDateTime.now().format(FMT);
        System.out.println("[LOG] " + agora + " — Salvando pedido #"
                + pedido.getNumeroPedido() + " — Cliente: " + pedido.getEmailCliente());

        String resultado = servico.salvar(pedido);

        agora = LocalDateTime.now().format(FMT);
        System.out.println("[LOG] " + agora + " — Pedido #" + pedido.getNumeroPedido() + " processado");

        return resultado;
    }
}
