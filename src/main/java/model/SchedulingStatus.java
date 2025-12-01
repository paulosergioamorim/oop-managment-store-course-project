package model;

public enum SchedulingStatus {
    PENDENTE("Pendente"),
    CONFIRMADO("Confirmado"),
    REJEITADO("Rejeitado"),
    CANCELADO("Cancelado"),
    EM_EXECUCAO("Em execução"),
    FINALIZADO("Finalizado");

    private String name;

    SchedulingStatus(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
