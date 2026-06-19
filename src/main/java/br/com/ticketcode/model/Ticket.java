package br.com.ticketcode.model;

import br.com.ticketcode.builder.TicketBuilder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Ticket {

    private final int numeroTicket;
    private final String titulo;
    private final String descricao;
    private final String emailSolicitante;
    private final String departamento;
    private final String versaoSistema;
    private final List<String> anexos;
    private final boolean urgente;

    private Ticket(TicketBuilder builder) {
        this.numeroTicket = builder.getNumeroTicket();
        this.titulo = builder.getTitulo();
        this.descricao = builder.getDescricao();
        this.emailSolicitante = builder.getEmailSolicitante();
        this.departamento = builder.getDepartamento();
        this.versaoSistema = builder.getVersaoSistema();
        this.anexos = new ArrayList<>(builder.getAnexos());
        this.urgente = builder.isUrgente();
    }

    public static Ticket fromBuilder(TicketBuilder builder) {
        return new Ticket(builder);
    }

    public int getNumeroTicket() {
        return numeroTicket;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getEmailSolicitante() {
        return emailSolicitante;
    }

    public String getDepartamento() {
        return departamento;
    }

    public String getVersaoSistema() {
        return versaoSistema;
    }

    public List<String> getAnexos() {
        return Collections.unmodifiableList(new ArrayList<>(anexos));
    }

    public boolean isUrgente() {
        return urgente;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "numeroTicket=" + numeroTicket +
                ", titulo='" + titulo + '\'' +
                ", descricao='" + descricao + '\'' +
                ", emailSolicitante='" + emailSolicitante + '\'' +
                ", departamento='" + departamento + '\'' +
                ", versaoSistema='" + versaoSistema + '\'' +
                ", anexos=" + anexos +
                ", urgente=" + urgente +
                '}';
    }
}
