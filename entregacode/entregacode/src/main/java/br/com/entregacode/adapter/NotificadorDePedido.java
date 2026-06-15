package br.com.entregacode.adapter;

import br.com.entregacode.model.Pedido;

public interface NotificadorDePedido {
    void notificarSalvamento(Pedido pedido, String prazoFormatado);
    void notificarEntrega(int numeroPedido, String statusFinal);
}
