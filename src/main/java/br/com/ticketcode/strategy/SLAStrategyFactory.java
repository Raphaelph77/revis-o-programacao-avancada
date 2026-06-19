package br.com.ticketcode.strategy;

public class SLAStrategyFactory {

    private SLAStrategyFactory() {
    }

    public static CalculadoraDeSLA criar(NivelUrgencia nivel) {
        if (nivel == null) {
            throw new IllegalArgumentException("Nível de urgência não pode ser nulo");
        }

        return switch (nivel) {
            case CRITICO -> new SLACritico();
            case ALTO -> new SLAAlto();
            case MEDIO -> new SLAMedio();
            case BAIXO -> new SLABaixo();
            case PLANEJADO -> new SLAPlanejado();
        };
    }
}
