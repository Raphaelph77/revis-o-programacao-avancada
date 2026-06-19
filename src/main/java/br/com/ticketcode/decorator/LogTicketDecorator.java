package br.com.ticketcode.decorator;

import br.com.ticketcode.model.Ticket;

import java.time.LocalDateTime;

public class LogTicketDecorator implements ServicoDeTicket {

    private final ServicoDeTicket servico;

    public LogTicketDecorator(ServicoDeTicket servico) {
        this.servico = servico;
    }

    @Override
    public String registrar(Ticket ticket) {
        System.out.println("[LOG] " + LocalDateTime.now()
                + " — Registrando ticket #" + ticket.getNumeroTicket()
                + " — Solicitante: " + ticket.getEmailSolicitante());

        String resultado = servico.registrar(ticket);

        System.out.println("[LOG] " + LocalDateTime.now()
                + " — Ticket #" + ticket.getNumeroTicket() + " processado");

        return resultado;
    }
}
