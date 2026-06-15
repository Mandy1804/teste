package br.com.entregacode.observer;

import br.com.entregacode.strategy.NivelEntrega;

import java.time.LocalDateTime;

public class PedidoSalvoEvento {

    private final int numeroPedido;
    private final String emailCliente;
    private final String tituloPedido;
    private final String nomeCategoria;
    private final NivelEntrega nivelEntrega;
    private final LocalDateTime prazoEntrega;
    private final LocalDateTime salvoEm;

    public PedidoSalvoEvento(int numeroPedido, String emailCliente, String tituloPedido,
                              String nomeCategoria, NivelEntrega nivelEntrega,
                              LocalDateTime prazoEntrega) {
        this.numeroPedido  = numeroPedido;
        this.emailCliente  = emailCliente;
        this.tituloPedido  = tituloPedido;
        this.nomeCategoria = nomeCategoria;
        this.nivelEntrega  = nivelEntrega;
        this.prazoEntrega  = prazoEntrega;
        this.salvoEm       = LocalDateTime.now();
    }

    public int getNumeroPedido()    { return numeroPedido; }
    public String getEmailCliente() { return emailCliente; }
    public String getTituloPedido() { return tituloPedido; }
    public String getNomeCategoria(){ return nomeCategoria; }
    public NivelEntrega getNivelEntrega() { return nivelEntrega; }
    public LocalDateTime getPrazoEntrega(){ return prazoEntrega; }
    public LocalDateTime getSalvoEm()     { return salvoEm; }
}
