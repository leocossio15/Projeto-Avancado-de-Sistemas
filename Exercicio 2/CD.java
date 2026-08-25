public class CD extends MemoriaS {
    public static final int ABERTO = 0;
    public static final int FECHADO = 1;
    
    private int estado;

    public CD (int newTotal,int newUnidade) {
        super(newTotal, newUnidade);
        this.estado = ABERTO;
    }

    @Override
    public double getPerda() {
        return 0.98;
    }

    @Override
    public double getEspacoDisponivelRealKB() {
        return getEspacoDisponivelKB() * getPerda();
    }

    @Override
    public boolean GravaKB(int newTamanho) {
        if (estado == ABERTO) {
            estado = FECHADO;
            return super.GravaKB(newTamanho);
        }
        return false;
    }

    public String getEstado() {
        switch (estado) {
            case ABERTO:
                return "ABERTO";
            case FECHADO:
                return "FECHADO";
            default:
                return "DESCONHECIDO";
        }
    }

    @Override
    public String toString() {
        return "CD Estado: " + getEstado() + " Percentual Disponível: " + getPercentualDisponivel() + " % Espaço Total: " + getConverteKB(total) + " KB Espaço Disponível Real: " + getEspacoDisponivelRealKB() + " KB Perda: " + getPerda() + " %";
    }
}
