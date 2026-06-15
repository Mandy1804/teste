package br.com.entregacode;

import br.com.entregacode.adapter.MensageriaNotificadorAdapter;
import br.com.entregacode.adapter.NotificadorDePedido;
import br.com.entregacode.decorator.LogPedidoDecorator;
import br.com.entregacode.decorator.PedidoServiceImpl;
import br.com.entregacode.decorator.ServicoDePedido;
import br.com.entregacode.decorator.ValidacaoDuplicidadeDecorator;
import br.com.entregacode.factory.CategoriaPedido;
import br.com.entregacode.factory.CategoriaPedidoFactory;
import br.com.entregacode.factory.TipoCategoria;
import br.com.entregacode.model.Pedido;
import br.com.entregacode.observer.*;
import br.com.entregacode.strategy.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Main {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public static void main(String[] args) throws Exception {

        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║         ENTREGACODE — Sistema de Pedidos     ║");
        System.out.println("╚══════════════════════════════════════════════╝\n");

        // ══════════════════════════════════════════════════════════════════════
        // PADRÃO 1 — FACTORY METHOD: Criação de categorias
        // ══════════════════════════════════════════════════════════════════════
        System.out.println("══════════ [FACTORY METHOD] Categorias ══════════");

        CategoriaPedido catAlimentacao   = CategoriaPedidoFactory.criar(TipoCategoria.ALIMENTACAO);
        CategoriaPedido catFarmacia      = CategoriaPedidoFactory.criar(TipoCategoria.FARMACIA);
        CategoriaPedido catDocumentos    = CategoriaPedidoFactory.criar(TipoCategoria.DOCUMENTOS);
        CategoriaPedido catEletronicos   = CategoriaPedidoFactory.criar(TipoCategoria.ELETRONICOS);

        for (CategoriaPedido cat : List.of(catAlimentacao, catFarmacia, catDocumentos, catEletronicos)) {
            System.out.println("  Nome: " + cat.getNome()
                    + " | Descrição: " + cat.getDescricao()
                    + " | Peso: " + cat.getPeso());
        }
        System.out.println();

        // ══════════════════════════════════════════════════════════════════════
        // PADRÃO 2 — BUILDER: Montagem de pedidos
        // ══════════════════════════════════════════════════════════════════════
        System.out.println("══════════ [BUILDER] Montagem de Pedidos ══════════");

        // Pedido completo (todos os atributos)
        Pedido pedido1 = new Pedido.Builder()
                .numeroPedido(1)
                .titulo("Pizza Grande + Refrigerante")
                .descricao("1 pizza calabresa grande e 1 Coca-Cola 2L sem gelo")
                .emailCliente("joao@email.com")
                .enderecoCentral("Unidade Centro")
                .observacoes("Entregar no portão dos fundos")
                .itens(List.of("Pizza Calabresa GG", "Coca-Cola 2L"))
                .urgente(true)
                .build();

        // Pedido simples (só obrigatórios)
        Pedido pedido2 = new Pedido.Builder()
                .numeroPedido(2)
                .titulo("Remédio para pressão")
                .descricao("Losartana 50mg — 1 caixa")
                .emailCliente("maria@email.com")
                .build();

        System.out.println(pedido1);
        System.out.println();
        System.out.println(pedido2);
        System.out.println();

        // Demonstração de exceção com e-mail inválido
        System.out.println("[BUILDER] Tentando criar pedido com e-mail inválido...");
        try {
            new Pedido.Builder()
                    .numeroPedido(99)
                    .titulo("Teste")
                    .descricao("Descricao teste")
                    .emailCliente("email-invalido-sem-arroba")
                    .build();
        } catch (Exception e) {
            System.out.println("[BUILDER] Exceção capturada: " + e.getMessage());
        }
        System.out.println();

        // ══════════════════════════════════════════════════════════════════════
        // PADRÃO 3 — STRATEGY: Cálculo de prazo de entrega
        // ══════════════════════════════════════════════════════════════════════
        System.out.println("══════════ [STRATEGY] Prazo de Entrega ══════════");

        GerenciadorDePrazo gerenciador = new GerenciadorDePrazo();
        gerenciador.exibirPrazo(pedido1, PrazoStrategyFactory.criar(NivelEntrega.EXPRESSO));
        gerenciador.exibirPrazo(pedido1, PrazoStrategyFactory.criar(NivelEntrega.NORMAL));
        gerenciador.exibirPrazo(pedido2, PrazoStrategyFactory.criar(NivelEntrega.ECONOMICO));
        System.out.println();

        // ══════════════════════════════════════════════════════════════════════
        // PADRÃO 4 — ADAPTER: Notificação via mensageria do fornecedor
        // ══════════════════════════════════════════════════════════════════════
        System.out.println("══════════ [ADAPTER] Mensageria ══════════");

        NotificadorDePedido notificador = new MensageriaNotificadorAdapter();

        String prazoFormatado = LocalDateTime.now().plusHours(1).format(FMT);
        notificador.notificarSalvamento(pedido1, prazoFormatado);
        System.out.println();
        notificador.notificarEntrega(pedido1.getNumeroPedido(), "Entregue com sucesso ao cliente");
        System.out.println();

        // ══════════════════════════════════════════════════════════════════════
        // PADRÃO 5 — DECORATOR: Log + Validação de duplicidade
        // ══════════════════════════════════════════════════════════════════════
        System.out.println("══════════ [DECORATOR] Salvar com Log e Validação ══════════");

        // Composição: Log envolve Validação que envolve a implementação real
        ServicoDePedido servico = new LogPedidoDecorator(
                                      new ValidacaoDuplicidadeDecorator(
                                          new PedidoServiceImpl()));

        System.out.println(servico.salvar(pedido1));
        System.out.println(servico.salvar(pedido2));

        // Tentativa de salvar pedido duplicado
        System.out.println("\n[DECORATOR] Tentando salvar pedido #1 novamente (duplicado)...");
        try {
            servico.salvar(pedido1);
        } catch (IllegalStateException e) {
            System.out.println("[DECORATOR] Exceção capturada: " + e.getMessage());
        }
        System.out.println();

        // ══════════════════════════════════════════════════════════════════════
        // PADRÃO 6 — OBSERVER: Evento de pedido salvo
        // ══════════════════════════════════════════════════════════════════════
        System.out.println("══════════ [OBSERVER] Notificação de Pedido Salvo ══════════");

        // Instanciar observers
        ConfirmacaoClienteObserver confirmacao = new ConfirmacaoClienteObserver();
        FilaMotoboysObserver        filaMotoboys = new FilaMotoboysObserver();
        MetricasMensageriaObserver  metricas    = new MetricasMensageriaObserver();

        // Registrar no publisher
        PedidoEventPublisher publisher = new PedidoEventPublisher();
        publisher.registrar(confirmacao);
        publisher.registrar(filaMotoboys);
        publisher.registrar(metricas);

        // Facade como ponto central
        PedidoFacade facade = new PedidoFacade(publisher);

        // Criar mais pedidos para a demonstração do observer
        Pedido pedido3 = new Pedido.Builder()
                .numeroPedido(3)
                .titulo("Contrato de Locação")
                .descricao("Envelope lacrado com contrato assinado")
                .emailCliente("carlos@firma.com")
                .build();

        Pedido pedido4 = new Pedido.Builder()
                .numeroPedido(4)
                .titulo("Smartphone Samsung")
                .descricao("Celular novo — embalagem original")
                .emailCliente("ana@loja.com")
                .urgente(true)
                .build();

        System.out.println("\n--- Abrindo pedido 1 (ALIMENTAÇÃO / EXPRESSO) ---");
        facade.salvarPedido(pedido1, NivelEntrega.EXPRESSO, catAlimentacao);

        System.out.println("\n--- Abrindo pedido 2 (FARMÁCIA / RAPIDO) ---");
        facade.salvarPedido(pedido2, NivelEntrega.RAPIDO, catFarmacia);

        System.out.println("\n--- Abrindo pedido 3 (DOCUMENTOS / NORMAL) ---");
        facade.salvarPedido(pedido3, NivelEntrega.NORMAL, catDocumentos);

        System.out.println("\n--- Abrindo pedido 4 (ELETRÔNICOS / EXPRESSO) ---");
        facade.salvarPedido(pedido4, NivelEntrega.EXPRESSO, catEletronicos);

        // Exibir fila de motoboys após todas as aberturas
        System.out.println();
        filaMotoboys.exibirFila();

        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║         Demonstração concluída com sucesso!  ║");
        System.out.println("╚══════════════════════════════════════════════╝");
    }
}
