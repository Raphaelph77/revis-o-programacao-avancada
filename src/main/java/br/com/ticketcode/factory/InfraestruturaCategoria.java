package br.com.ticketcode.factory;

class InfraestruturaCategoria implements CategoriaTicket {
    @Override
    public String getNome() {
        return "Infraestrutura";
    }

    @Override
    public String getDescricao() {
        return "Problemas relacionados a servidores, rede ou ambiente técnico";
    }

    @Override
    public int getPeso() {
        return 5;
    }
}
