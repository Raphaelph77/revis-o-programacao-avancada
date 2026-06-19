package br.com.ticketcode.factory;

class BugCategoria implements CategoriaTicket {
    @Override
    public String getNome() {
        return "Bug";
    }

    @Override
    public String getDescricao() {
        return "Falha ou erro que impede o funcionamento correto do sistema";
    }

    @Override
    public int getPeso() {
        return 5;
    }
}
