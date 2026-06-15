package br.com.entregacode.strategy;

import br.com.entregacode.model.Pedido;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GerenciadorDePrazo {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    // Não possui nenhum if/switch para calcular prazo — toda lógica está na estratégia
    public void exibirPrazo(Pedido pedido, CalculadoraDePrazo estrategia) {
        LocalDateTime agora   = LocalDateTime.now();
        LocalDateTime prazo   = estrategia.calcularPrazo(agora);

        System.out.println("─────────────────────────────────────────────");
        System.out.println("[PRAZO] Pedido #" + pedido.getNumeroPedido());
        System.out.println("[PRAZO] Nível  : " + estrategia.getNivelDescricao());
        System.out.println("[PRAZO] Abertura: " + agora.format(FMT));
        System.out.println("[PRAZO] Prazo   : " + prazo.format(FMT));
        System.out.println("─────────────────────────────────────────────");
    }
}
