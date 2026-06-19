package br.com.ticketcode.adapter;

import br.com.ticketcode.model.Ticket;

public class EmailNotificadorAdapter implements NotificadorDeTicket {

    private final SistemaEmailFornecedor sistemaEmailFornecedor;
    private String ultimoEmailSolicitante;

    public EmailNotificadorAdapter() {
        this.sistemaEmailFornecedor = new SistemaEmailFornecedor();
    }

    @Override
    public void notificarAbertura(Ticket ticket, String prazoFormatado) {
        this.ultimoEmailSolicitante = ticket.getEmailSolicitante();

        sistemaEmailFornecedor.enviarMensagem(
                ticket.getEmailSolicitante(),
                "Ticket #" + ticket.getNumeroTicket() + " aberto",
                "Seu ticket '" + ticket.getTitulo() + "' foi aberto. Prazo: " + prazoFormatado
        );
    }

    @Override
    public void notificarEncerramento(int numeroTicket, String resolucao) {
        String destinatario = ultimoEmailSolicitante != null ? ultimoEmailSolicitante : "solicitante@nao-informado.com";

        sistemaEmailFornecedor.enviarAlerta(
                destinatario,
                "TICKET_FECHADO",
                "Ticket #" + numeroTicket + " encerrado. Resolução: " + resolucao
        );
    }
}
