package br.com.entregacode.factory;

class CategoriaAlimentacao implements CategoriaPedido {
    public String getNome()      { return "ALIMENTAÇÃO"; }
    public String getDescricao() { return "Pedidos de comida e bebida — alta perecibilidade."; }
    public int getPeso()         { return 5; }
}

class CategoriaFarmacia implements CategoriaPedido {
    public String getNome()      { return "FARMÁCIA"; }
    public String getDescricao() { return "Medicamentos e produtos de saúde — prioridade elevada."; }
    public int getPeso()         { return 4; }
}

class CategoriaDocumentos implements CategoriaPedido {
    public String getNome()      { return "DOCUMENTOS"; }
    public String getDescricao() { return "Contratos, cartas e envelopes — requer cuidado no manuseio."; }
    public int getPeso()         { return 3; }
}

class CategoriaEletronicos implements CategoriaPedido {
    public String getNome()      { return "ELETRÔNICOS"; }
    public String getDescricao() { return "Dispositivos e acessórios eletrônicos — alto valor agregado."; }
    public int getPeso()         { return 3; }
}

class CategoriaMercado implements CategoriaPedido {
    public String getNome()      { return "MERCADO"; }
    public String getDescricao() { return "Compras de supermercado — peso variável e múltiplos volumes."; }
    public int getPeso()         { return 2; }
}
