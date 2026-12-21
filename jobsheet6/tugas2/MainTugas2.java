package tugas2;

public class MainTugas2 {
    public static void main(String[] args) {
        TelevisiModern tv = new TelevisiModern("Samsung", 100);
        System.out.println("Channel aktif: " + tv.getChannelAktif());
        tv.pindahChannel(20);
        System.out.println("Channel aktif sekarang: " + tv.getChannelAktif());
        tv.mainkanDVD();
        tv.masukkanDVD("The Matrix");
        tv.gantiModusTampilan("HDMI");
        tv.mainkanDVD();
        tv.pindahChannel(150);
        System.out.println("Channel aktif setelah uji 150: " + tv.getChannelAktif());
    }
}
