package br.com.ticketcode;

import br.com.ticketcode.adapter.EmailNotificadorAdapter;
import br.com.ticketcode.adapter.NotificadorDeTicket;
import br.com.ticketcode.builder.TicketBuilder;
import br.com.ticketcode.decorator.LogTicketDecorator;
import br.com.ticketcode.decorator.ServicoDeTicket;
import br.com.ticketcode.decorator.TicketServiceImpl;
import br.com.ticketcode.decorator.ValidacaoDuplicidadeDecorator;
import br.com.ticketcode.factory.CategoriaTicket;
import br.com.ticketcode.factory.CategoriaTicketFactory;
import br.com.ticketcode.factory.TipoCategoria;
import br.com.ticketcode.model.Ticket;
import br.com.ticketcode.observer.ConfirmacaoSolicitanteObserver;
import br.com.ticketcode.observer.FilaAtendimentoObserver;
import br.com.ticketcode.observer.MetricasObserver;
import br.com.ticketcode.observer.TicketEventPublisher;
import br.com.ticketcode.observer.TicketFacade;
import br.com.ticketcode.strategy.GerenciadorDeSLA;
import br.com.ticketcode.strategy.NivelUrgencia;
import br.com.ticketcode.strategy.SLAStrategyFactory;

public class Main {

    public static void main(String[] args) {
        System.out.println("==============================");
        System.out.println("TICKETCODE - REVISÃO DA PROVA");
        System.out.println("==============================");

        System.out.println("\n=== 1. FACTORY METHOD ===");
        CategoriaTicket categoriaBug = CategoriaTicketFactory.criar(TipoCategoria.BUG);
        CategoriaTicket categoriaDuvida = CategoriaTicketFactory.criar(TipoCategoria.DUVIDA);
        CategoriaTicket categoriaInfra = CategoriaTicketFactory.criar(TipoCategoria.INFRAESTRUTURA);

        System.out.println(categoriaBug);
        exibirCategoria(categoriaDuvida);
        exibirCategoria(categoriaInfra);

        System.out.println("\n=== 2. BUILDER ===");
        Ticket ticket1 = new TicketBuilder()
                .numeroTicket(1)
                .titulo("Erro ao fazer login")
                .descricao("Cliente informou que não consegue acessar o sistema com senha correta")
                .emailSolicitante("cliente1@email.com")
                .departamento("Suporte")
                .versaoSistema("2.5.1")
                .adicionarAnexo("print-login.png")
                .adicionarAnexo("log-login.txt")
                .urgente(true)
                .build();

        Ticket ticket2 = new TicketBuilder()
                .numeroTicket(2)
                .titulo("Dúvida sobre relatório")
                .descricao("Cliente deseja entender como exportar o relatório mensal")
                .emailSolicitante("cliente2@email.com")
                .build();

        System.out.println(ticket1);
        System.out.println(ticket2);

        System.out.println("\nTentando criar ticket com e-mail inválido:");
        try {
            new TicketBuilder()
                    .numeroTicket(3)
                    .titulo("Ticket inválido")
                    .descricao("Esse ticket deve lançar exceção")
                    .emailSolicitante("email-sem-arroba")
                    .build();
        } catch (IllegalArgumentException e) {
            System.out.println("Exceção esperada: " + e.getMessage());
        }

        System.out.println("\n=== 3. STRATEGY ===");
        GerenciadorDeSLA gerenciadorDeSLA = new GerenciadorDeSLA();
        gerenciadorDeSLA.exibirPrazo(ticket1, SLAStrategyFactory.criar(NivelUrgencia.CRITICO));
        gerenciadorDeSLA.exibirPrazo(ticket1, SLAStrategyFactory.criar(NivelUrgencia.ALTO));
        gerenciadorDeSLA.exibirPrazo(ticket2, SLAStrategyFactory.criar(NivelUrgencia.MEDIO));

        System.out.println("\n=== 4. ADAPTER ===");
        NotificadorDeTicket notificador = new EmailNotificadorAdapter();
        notificador.notificarAbertura(ticket1, "4 horas");
        notificador.notificarEncerramento(ticket1.getNumeroTicket(), "Senha redefinida e acesso normalizado");

        System.out.println("\n=== 5. DECORATOR ===");
        ServicoDeTicket servico = new LogTicketDecorator(
                new ValidacaoDuplicidadeDecorator(
                        new TicketServiceImpl()
                )
        );

        System.out.println(servico.registrar(ticket1));
        System.out.println(servico.registrar(ticket2));

        System.out.println("\nTentando registrar ticket duplicado:");
        try {
            servico.registrar(ticket1);
        } catch (IllegalStateException e) {
            System.out.println("Exceção esperada: " + e.getMessage());
        }

        System.out.println("\n=== 6. OBSERVER ===");
        TicketEventPublisher publisher = new TicketEventPublisher();
        FilaAtendimentoObserver filaObserver = new FilaAtendimentoObserver();

        publisher.registrar(new ConfirmacaoSolicitanteObserver());
        publisher.registrar(filaObserver);
        publisher.registrar(new MetricasObserver());

        TicketFacade facade = new TicketFacade(publisher);

        facade.abrirTicket(ticket1, NivelUrgencia.CRITICO, categoriaBug);
        facade.abrirTicket(ticket2, NivelUrgencia.MEDIO, categoriaDuvida);

        Ticket ticket4 = new TicketBuilder()
                .numeroTicket(4)
                .titulo("Servidor instável")
                .descricao("Sistema apresenta lentidão e quedas intermitentes")
                .emailSolicitante("infra@email.com")
                .departamento("Infraestrutura")
                .urgente(true)
                .build();

        Ticket ticket5 = new TicketBuilder()
                .numeroTicket(5)
                .titulo("Erro na rede interna")
                .descricao("Alguns usuários não conseguem acessar o sistema interno")
                .emailSolicitante("rede@email.com")
                .departamento("Infraestrutura")
                .build();

        facade.abrirTicket(ticket4, NivelUrgencia.ALTO, categoriaInfra);
        facade.abrirTicket(ticket5, NivelUrgencia.BAIXO, categoriaInfra);

        System.out.println();
        filaObserver.exibirFila();
    }

    private static void exibirCategoria(CategoriaTicket categoria) {
        System.out.println("Nome: " + categoria.getNome());
        System.out.println("Descrição: " + categoria.getDescricao());
        System.out.println("Peso: " + categoria.getPeso());
        System.out.println();
    }
}
