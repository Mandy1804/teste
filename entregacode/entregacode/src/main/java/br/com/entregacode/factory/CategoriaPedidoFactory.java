package br.com.entregacode.factory;

public class CategoriaPedidoFactory {

    public static CategoriaPedido criar(TipoCategoria tipo) throws Exception {
        if (tipo == null)
            throw new Exception("Tipo de categoria não pode ser nulo.");

        return switch (tipo) {
            case ALIMENTACAO  -> new CategoriaAlimentacao();
            case FARMACIA     -> new CategoriaFarmacia();
            case DOCUMENTOS   -> new CategoriaDocumentos();
            case ELETRONICOS  -> new CategoriaEletronicos();
            case MERCADO      -> new CategoriaMercado();
        };
    }
}
