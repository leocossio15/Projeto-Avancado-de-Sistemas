public abstract class MemoriaS {
    public static final int BYTE = 0;
    public static final int KB = 1;
    public static final int MB = 2;
    public static final int GB = 3;

    protected double total;
    protected double utilizadoKB;
    protected int unidade;

    public MemoriaS(int newTotal,int newUnidade) {
        this.total = newTotal;
        this.unidade = newUnidade;
        this.utilizadoKB = 0;
    }

    public MemoriaS(int newTotal) {
        this(newTotal, KB);
    }

    public abstract double getPerda();
    public abstract double getEspacoDisponivelRealKB();

    protected double getConverteKB(double valor) {
        switch (unidade) {
            case BYTE:
                return valor / 1024;
            case KB:
                return valor;
            case MB:
                return valor * 1024;
            case GB:
                return valor * 1024 * 1024;
            default:
                return valor;
        }
    }

    protected double getEspacoDisponivelKB() {
        return getConverteKB(total) - utilizadoKB;
    }

    public boolean GravaKB(int newTamanho) {
        if (getEspacoDisponivelRealKB() >= newTamanho) {
            utilizadoKB += newTamanho;
            return true;
        } else {
            return false;
        }
    }

    public String getUnidade(int unidade) {
        switch (unidade) {
            case BYTE:
                return "BYTE";
            case KB:
                return "KB";
            case MB:
                return "MB";
            case GB:
                return "GB";
            default:
                return "UNIDADE INVALIDA";
        }
    }

    public double getPercentualDisponivel() {
        return getEspacoDisponivelRealKB() / (getConverteKB(total) * 100);
    }

    @Override
    public String toString() {
        return "Espaço disponível: " + getPercentualDisponivel() + "% Espaço total: " + getConverteKB(total) + "KB Espaço disponível real: " + getEspacoDisponivelRealKB() + "KB Perda: " + getPerda() + "%";
    }
}
