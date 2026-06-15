package br.com.entregacode.strategy;

import java.time.LocalDateTime;

public interface CalculadoraDePrazo {
    LocalDateTime calcularPrazo(LocalDateTime abertura);
    String getNivelDescricao();
}
