package percobaan5;

public class MainPercobaan5 {
    public static void main(String[] args) {
        Desktop desk = new Desktop("Dell", 2048, 3500, "Canon");
        Laptop lap = new Laptop("Asus", 4096, 2500, 720);
        Workstation ws = new Workstation("HP", 16384, 4200, "Epson", "RTX 4070");

        desk.showInfo();
        System.out.println();
        lap.showInfo();
        System.out.println();
        ws.showInfo();
        System.out.println();
        desk.nyalakanKomputer();
    }
}
