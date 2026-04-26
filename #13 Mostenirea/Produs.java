public class Produs {
    private String cod;
    private String nume;
    private int cantitate;
    protected double pretBaza;

    public Produs(String cod, String nume, double pretBaza, int cantitate) {
        this.cod = cod;
        this.nume = nume;
        this.pretBaza = pretBaza;
        this.cantitate = cantitate;
    }

    public double getPret() {
        return pretBaza;
    }

    public String getCod() {
        return cod;
    }

    public String getNume() {
        return nume;
    }

    public int getCantitate() {
        return cantitate;
    }

    public void adaugaCantitate(int q) {
        cantitate = cantitate + q;
    }

    public String toString() {
        return "Cod: " + cod + ", Nume: " + nume + ", Pret: " + getPret() + ", Cantitate: " + cantitate;
    }
}
