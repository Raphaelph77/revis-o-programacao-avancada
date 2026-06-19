package br.com.ticketcode.factory;

class AcessoCategoria implements CategoriaTicket {
    @Override
    public String getNome() {
        return "Acesso";
    }

    @Override
    public String getDescricao() {
        return "Problemas relacionados a login, senha ou permissão de usuário";
    }

    @Override
    public int getPeso() {
        return 4;
    }
}
