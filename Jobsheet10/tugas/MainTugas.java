package tugas;

public class MainTugas {
    public static void main(String[] args) {
        Keledai keledai = new Keledai("Keledai", 4, "Hehehehe", "Abu-Abu");
        keledai.displayData();
        System.out.println();

        Gorilla gorilla = new Gorilla("Gulali", 4, "Haaum Hauum", "Hitam Manis");
        gorilla.displayData();
        System.out.println();

        Singa singa = new Singa("CingaCing", 4, "Roaar Roaaar", "Coklat");
        singa.displayData();
    }
}
