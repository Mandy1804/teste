package br.com.entregacode.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pedido {

    private final int numeroPedido;
    private final String titulo;
    private final String descricao;
    private final String emailCliente;
    private final String enderecoCentral;
    private final String observacoes;
    private final List<String> itens;
    private final boolean urgente;

    private Pedido(Builder builder) {
        this.numeroPedido   = builder.numeroPedido;
        this.titulo         = builder.titulo;
        this.descricao      = builder.descricao;
        this.emailCliente   = builder.emailCliente;
        this.enderecoCentral = builder.enderecoCentral;
        this.observacoes    = builder.observacoes;
        this.itens          = Collections.unmodifiableList(new ArrayList<>(builder.itens));
        this.urgente        = builder.urgente;
    }

    // ── Getters ────────────────────────────────────────────────────────────────

    public int getNumeroPedido()     { return numeroPedido; }
    public String getTitulo()        { return titulo; }
    public String getDescricao()     { return descricao; }
    public String getEmailCliente()  { return emailCliente; }
    public String getEnderecoCentral() { return enderecoCentral; }
    public String getObservacoes()   { return observacoes; }
    public List<String> getItens()   { return itens; }
    public boolean isUrgente()       { return urgente; }

    @Override
    public String toString() {
        return "Pedido {" +
                "\n  numeroPedido   = " + numeroPedido +
                "\n  titulo         = '" + titulo + '\'' +
                "\n  descricao      = '" + descricao + '\'' +
                "\n  emailCliente   = '" + emailCliente + '\'' +
                "\n  enderecoCentral= '" + enderecoCentral + '\'' +
                "\n  observacoes    = '" + observacoes + '\'' +
                "\n  itens          = " + itens +
                "\n  urgente        = " + urgente +
                "\n}";
    }

    // ── Builder ────────────────────────────────────────────────────────────────

    public static class Builder {

        // Obrigatórios
        private int    numeroPedido;
        private String titulo;
        private String descricao;
        private String emailCliente;

        // Opcionais
        private String       enderecoCentral = "Central Principal";
        private String       observacoes     = "Sem observações";
        private List<String> itens           = new ArrayList<>();
        private boolean      urgente         = false;

        public Builder numeroPedido(int numeroPedido) {
            this.numeroPedido = numeroPedido;
            return this;
        }

        public Builder titulo(String titulo) {
            this.titulo = titulo;
            return this;
        }

        public Builder descricao(String descricao) {
            this.descricao = descricao;
            return this;
        }

        public Builder emailCliente(String emailCliente) {
            this.emailCliente = emailCliente;
            return this;
        }

        public Builder enderecoCentral(String enderecoCentral) {
            this.enderecoCentral = enderecoCentral;
            return this;
        }

        public Builder observacoes(String observacoes) {
            this.observacoes = observacoes;
            return this;
        }

        public Builder itens(List<String> itens) {
            this.itens = itens;
            return this;
        }

        public Builder urgente(boolean urgente) {
            this.urgente = urgente;
            return this;
        }

        public Pedido build() throws Exception {
            if (numeroPedido <= 0)
                throw new Exception("Número do pedido deve ser maior que zero.");
            if (titulo == null || titulo.isBlank())
                throw new Exception("Título do pedido é obrigatório.");
            if (descricao == null || descricao.isBlank())
                throw new Exception("Descrição do pedido é obrigatória.");
            if (emailCliente == null || !emailCliente.contains("@"))
                throw new Exception("E-mail do cliente é inválido ou não foi informado.");
            return new Pedido(this);
        }
    }
}
