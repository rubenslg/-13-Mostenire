public class ProdusCompensat extends Produs {
    private double coeficient;

    public ProdusCompensat(String cod, String nume, double pretBaza, int cantitate, double coeficient) {
        super(cod, nume, pretBaza, cantitate);
        this.coeficient = coeficient;
    }

    public double getPret() {
        return pretBaza * coeficient;
    }
}
