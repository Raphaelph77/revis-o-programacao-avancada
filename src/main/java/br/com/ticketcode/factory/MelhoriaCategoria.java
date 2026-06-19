package br.com.ticketcode.factory;

class MelhoriaCategoria implements CategoriaTicket {
    @Override
    public String getNome() {
        return "Melhoria";
    }

    @Override
    public String getDescricao() {
        return "Solicitação de evolução ou melhoria em uma funcionalidade existente";
    }

    @Override
    public int getPeso() {
        return 3;
    }
}
