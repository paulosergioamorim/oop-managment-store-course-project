package models;

public enum SchedulingStatus {
    PENDENTE("Pendente"),
    CONFIRMADO("Confirmado"),
    REJEITADO("Rejeitado"),
    CANCELADO("Cancelado"),
    EM_EXECUCAO("Em execução"),
    FINALIZADO("Finalizado");

    private final String name;

    SchedulingStatus(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
