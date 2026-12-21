package tugas1;

public class CekTugas3 {
    public static void main(String[] args) {
        // 1. OK (upcasting implisit)
        Zombie z = new WalkingZombie(100, 1);
        Destroyable d = z;
        System.out.println("1 & 2 OK: " + d.getClass().getSimpleName());

        // 3. Error kompilasi: Destroyable tidak bisa langsung ke Zombie tanpa cast
        // Zombie z2 = d;

        // 4. OK (downcasting valid)
        Zombie z3 = (Zombie) d;
        System.out.println("4 OK: " + z3.getClass().getSimpleName());

        // 5. Error kompilasi: Zombie adalah abstract class
        // Zombie z4 = new Zombie(100, 1);

        // 6. Error kompilasi: Plant bukan implementor Destroyable
        // Destroyable d2 = new Plant();

        // 7. OK
        Zombie z5 = new JumpingZombie(100, 2);

        // 8. Error kompilasi (inconvertible types: JumpingZombie cannot be cast to WalkingZombie)
        // WalkingZombie w = (WalkingZombie) z5;
    }
}
