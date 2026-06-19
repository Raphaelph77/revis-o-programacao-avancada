package br.com.ticketcode.builder;

import br.com.ticketcode.model.Ticket;

import java.util.ArrayList;
import java.util.List;

public class TicketBuilder {

    private int numeroTicket;
    private String titulo;
    private String descricao;
    private String emailSolicitante;
    private String departamento = "Geral";
    private String versaoSistema = "Não informada";
    private List<String> anexos = new ArrayList<>();
    private boolean urgente = false;

    public TicketBuilder numeroTicket(int numeroTicket) {
        this.numeroTicket = numeroTicket;
        return this;
    }

    public TicketBuilder titulo(String titulo) {
        this.titulo = titulo;
        return this;
    }

    public TicketBuilder descricao(String descricao) {
        this.descricao = descricao;
        return this;
    }

    public TicketBuilder emailSolicitante(String emailSolicitante) {
        this.emailSolicitante = emailSolicitante;
        return this;
    }

    public TicketBuilder departamento(String departamento) {
        if (departamento != null && !departamento.isBlank()) {
            this.departamento = departamento;
        }
        return this;
    }

    public TicketBuilder versaoSistema(String versaoSistema) {
        if (versaoSistema != null && !versaoSistema.isBlank()) {
            this.versaoSistema = versaoSistema;
        }
        return this;
    }

    public TicketBuilder anexos(List<String> anexos) {
        if (anexos != null) {
            this.anexos = new ArrayList<>(anexos);
        }
        return this;
    }

    public TicketBuilder adicionarAnexo(String anexo) {
        if (anexo != null && !anexo.isBlank()) {
            this.anexos.add(anexo);
        }
        return this;
    }

    public TicketBuilder urgente(boolean urgente) {
        this.urgente = urgente;
        return this;
    }

    public Ticket build() {
        validar();
        return Ticket.fromBuilder(this);
    }

    private void validar() {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título não pode ser nulo ou vazio");
        }

        if (emailSolicitante == null || !emailSolicitante.contains("@")) {
            throw new IllegalArgumentException("E-mail do solicitante é inválido");
        }

        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("Descrição não pode ser nula ou vazia");
        }

        if (numeroTicket <= 0) {
            throw new IllegalArgumentException("Número do ticket deve ser maior que zero");
        }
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
        return new ArrayList<>(anexos);
    }

    public boolean isUrgente() {
        return urgente;
    }
}
