package rentalps;

// Superclass: data umum semua konsol di tempat rental
public class Konsol {
    protected String nama;
    protected int tarifPerJam;
    protected Pelanggan pemakai; // null berarti konsol kosong
    private static int jumlahKonsol = 0; // static: dihitung untuk semua object

    public Konsol() {
        this("Konsol", 5000);
    }

    public Konsol(String nama, int tarifPerJam) {
        this.nama = nama;
        this.tarifPerJam = tarifPerJam;
        this.pemakai = null;
        jumlahKonsol++;
    }

    public String getNama() {
        return nama;
    }

    public Pelanggan getPemakai() {
        return pemakai;
    }

    public boolean isDipakai() {
        return pemakai != null;
    }

    public static int getJumlahKonsol() {
        return jumlahKonsol;
    }

    public void mulai(Pelanggan pelanggan) {
        this.pemakai = pelanggan;
    }

    public void selesai() {
        this.pemakai = null;
    }

    public int hitungBiaya(int jam) {
        return jam * tarifPerJam;
    }

    public String info() {
        String status = isDipakai() ? "dipakai " + pemakai.getNama() : "kosong";
        return String.format("%-8s | %-12s | %-18s", nama, "Rp" + tarifPerJam + "/jam", status);
    }
}
