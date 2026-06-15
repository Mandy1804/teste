package br.com.entregacode.observer;

import java.util.HashMap;
import java.util.Map;

public class MetricasMensageriaObserver implements PedidoSalvoObserver {

    private final Map<String, Integer> contagemPorCategoria = new HashMap<>();

    @Override
    public void aoSalvarPedido(PedidoSalvoEvento evento) {
        String cat = evento.getNomeCategoria();
        contagemPorCategoria.merge(cat, 1, Integer::sum);
        System.out.println("[MÉTRICAS] Categoria '" + cat + "': "
                + contagemPorCategoria.get(cat) + " pedido(s) salvo(s) no total");
    }
}
