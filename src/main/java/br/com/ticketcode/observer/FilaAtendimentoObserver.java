package br.com.ticketcode.observer;

import java.util.ArrayList;
import java.util.List;

public class FilaAtendimentoObserver implements TicketAbertoObserver {

    private final List<String> fila = new ArrayList<>();

    @Override
    public void aoAbrirTicket(TicketAbertoEvento evento) {
        String itemFila = "#" + evento.getNumeroTicket()
                + " | " + evento.getTituloTicket()
                + " | " + evento.getNivelUrgencia()
                + " | Prazo: " + evento.getPrazoAtendimento();

        fila.add(itemFila);

        System.out.println("[FILA] Ticket #" + evento.getNumeroTicket()
                + " adicionado. Total na fila: " + fila.size() + " ticket(s)");
    }

    public void exibirFila() {
        System.out.println("--- FILA DE ATENDIMENTO ---");
        for (String ticket : fila) {
            System.out.println(ticket);
        }
    }
}
