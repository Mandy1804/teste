package br.com.entregacode.strategy;

import br.com.entregacode.model.Pedido;

public class PrazoStrategyFactory {

    public static CalculadoraDePrazo criar(NivelEntrega nivel) throws Exception {
        if (nivel == null) throw new Exception("Nível de entrega não pode ser nulo.");
        return switch (nivel) {
            case EXPRESSO  -> new PrazoExpresso();
            case RAPIDO    -> new PrazoRapido();
            case NORMAL    -> new PrazoNormal();
            case ECONOMICO -> new PrazoEconomico();
            case AGENDADO  -> new PrazoAgendado();
        };
    }
}
