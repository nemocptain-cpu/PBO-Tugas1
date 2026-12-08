package rentalps;

public class Pelanggan {
    private int id;
    private String nama;
    private boolean member;
    private int totalJam;
    private static int nomorTerakhir = 0;

    public Pelanggan(String nama) {
        this(nama, false);
    }

    public Pelanggan(String nama, boolean member) {
        nomorTerakhir++;
        this.id = nomorTerakhir;
        this.nama = nama;
        this.member = member;
        this.totalJam = 0;
    }

    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public boolean isMember() {
        return member;
    }

    public void tambahJam(int jam) {
        totalJam += jam;
    }

    public String info() {
        String jenis = member ? "member" : "umum";
        return "ID " + id + " - " + nama + " (" + jenis + ") total main: " + totalJam + " jam";
    }
}
