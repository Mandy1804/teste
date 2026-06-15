package br.com.entregacode.strategy;

import java.time.LocalDateTime;

class PrazoExpresso implements CalculadoraDePrazo {
    public LocalDateTime calcularPrazo(LocalDateTime abertura) { return abertura.plusHours(1); }
    public String getNivelDescricao() { return "EXPRESSO — Entrega em até 1 hora"; }
}

class PrazoRapido implements CalculadoraDePrazo {
    public LocalDateTime calcularPrazo(LocalDateTime abertura) { return abertura.plusHours(3); }
    public String getNivelDescricao() { return "RÁPIDO — Entrega em até 3 horas"; }
}

class PrazoNormal implements CalculadoraDePrazo {
    public LocalDateTime calcularPrazo(LocalDateTime abertura) { return abertura.plusHours(8); }
    public String getNivelDescricao() { return "NORMAL — Entrega em até 8 horas"; }
}

class PrazoEconomico implements CalculadoraDePrazo {
    public LocalDateTime calcularPrazo(LocalDateTime abertura) { return abertura.plusHours(24); }
    public String getNivelDescricao() { return "ECONÔMICO — Entrega em até 24 horas"; }
}

class PrazoAgendado implements CalculadoraDePrazo {
    public LocalDateTime calcularPrazo(LocalDateTime abertura) { return abertura.plusHours(72); }
    public String getNivelDescricao() { return "AGENDADO — Entrega em até 72 horas"; }
}
