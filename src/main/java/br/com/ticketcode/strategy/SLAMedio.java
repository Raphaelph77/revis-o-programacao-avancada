package br.com.ticketcode.strategy;

import java.time.LocalDateTime;

class SLAMedio implements CalculadoraDeSLA {
    @Override
    public LocalDateTime calcularPrazo(LocalDateTime abertura) {
        return abertura.plusHours(24);
    }

    @Override
    public String getNivelDescricao() {
        return "MÉDIO, atendimento em até 24 horas";
    }
}
