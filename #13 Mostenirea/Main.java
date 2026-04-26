public class Main {
    public static void main(String[] args) {
        Depozit depozit = new Depozit(10);

        Produs p1 = new ProdusNecompensat("A001", "Faina", 5.0, 10);
        Produs p2 = new ProdusNecompensat("A002", "Zahar", 7.5, 5);
        Produs p3 = new ProdusCompensat("B001", "Lapte", 4.0, 20, 0.8);
        Produs p4 = new ProdusCompensat("B002", "Ulei", 12.0, 8, 0.9);

        depozit.adaugaProdus(p1);
        depozit.adaugaProdus(p2);
        depozit.adaugaProdus(p3);
        depozit.adaugaProdus(p4);

        Produs p5 = new ProdusNecompensat("A001", "Faina", 5.0, 15);
        depozit.adaugaProdus(p5);

        depozit.tipareseteInventarul();
    }
}
