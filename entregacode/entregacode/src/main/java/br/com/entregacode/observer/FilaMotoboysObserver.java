package br.com.entregacode.observer;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class FilaMotoboysObserver implements PedidoSalvoObserver {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private final List<String> fila = new ArrayList<>();

    @Override
    public void aoSalvarPedido(PedidoSalvoEvento evento) {
        String entrada = "#" + evento.getNumeroPedido()
                + " | " + evento.getTituloPedido()
                + " | " + evento.getNivelEntrega()
                + " | Prazo: " + evento.getPrazoEntrega().format(FMT);
        fila.add(entrada);
        System.out.println("[FILA MOTOBOYS] Pedido #" + evento.getNumeroPedido()
                + " adicionado. Total na fila: " + fila.size() + " pedido(s)");
    }

    public void exibirFila() {
        System.out.println("\n===== FILA DE MOTOBOYS =====");
        if (fila.isEmpty()) {
            System.out.println("(fila vazia)");
        } else {
            fila.forEach(System.out::println);
        }
        System.out.println("============================\n");
    }
}
