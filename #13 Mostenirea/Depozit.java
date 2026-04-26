public class Depozit {
    private Produs[] produse;
    private int nrProduse;

    public Depozit(int capacitateMaxima) {
        produse = new Produs[capacitateMaxima];
        nrProduse = 0;
    }

    public void adaugaProdus(Produs p) {
        for (int i = 0; i < nrProduse; i++) {
            if (produse[i].getCod().equals(p.getCod())) {
                produse[i].adaugaCantitate(p.getCantitate());
                return;
            }
        }
        if (nrProduse < produse.length) {
            produse[nrProduse] = p;
            nrProduse = nrProduse + 1;
        }
    }

    public void tipareseteInventarul() {
        System.out.println("Inventar depozit:");
        for (int i = 0; i < nrProduse; i++) {
            System.out.println(produse[i]);
        }
        System.out.println("Numar produse distincte: " + nrProduse);
    }
}
