package br.com.entregacode.adapter;

import br.com.entregacode.model.Pedido;

public class MensageriaNotificadorAdapter implements NotificadorDePedido {

    private final SistemaMensageriaFornecedor fornecedor;

    public MensageriaNotificadorAdapter() {
        this.fornecedor = new SistemaMensageriaFornecedor();
    }

    @Override
    public void notificarSalvamento(Pedido pedido, String prazoFormatado) {
        String destinatario = pedido.getEmailCliente();
        String assunto      = "Pedido #" + pedido.getNumeroPedido() + " salvo com sucesso";
        String corpo        = "Seu pedido '" + pedido.getTitulo()
                            + "' foi registrado. Prazo estimado de entrega: " + prazoFormatado;
        fornecedor.enviarMensagem(destinatario, assunto, corpo);
    }

    @Override
    public void notificarEntrega(int numeroPedido, String statusFinal) {
        // Neste ponto precisaríamos do e-mail; para simplificar usamos o campo de detalhe
        fornecedor.enviarAlerta("cliente@entrega.com", "PEDIDO_ENTREGUE",
                "Pedido #" + numeroPedido + " — " + statusFinal);
    }
}
