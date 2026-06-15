package br.com.entregacode.observer;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// ── 1. Confirmação para o cliente ─────────────────────────────────────────────
public class ConfirmacaoClienteObserver implements PedidoSalvoObserver {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    @Override
    public void aoSalvarPedido(PedidoSalvoEvento evento) {
        System.out.println("[CONFIRMAÇÃO] E-mail enviado para " + evento.getEmailCliente()
                + " — Pedido #" + evento.getNumeroPedido()
                + " recebido. Prazo: " + evento.getPrazoEntrega().format(FMT));
    }
}
