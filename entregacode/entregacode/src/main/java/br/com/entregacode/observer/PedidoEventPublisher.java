package br.com.entregacode.observer;

import java.util.ArrayList;
import java.util.List;

public class PedidoEventPublisher {

    private final List<PedidoSalvoObserver> observers = new ArrayList<>();

    public void registrar(PedidoSalvoObserver observer) {
        observers.add(observer);
    }

    public void publicarPedidoSalvo(PedidoSalvoEvento evento) {
        for (PedidoSalvoObserver observer : observers) {
            try {
                observer.aoSalvarPedido(evento);
            } catch (Exception e) {
                System.err.println("[PUBLISHER] Erro ao notificar observer "
                        + observer.getClass().getSimpleName() + ": " + e.getMessage());
            }
        }
    }
}
