package rentalps;

// Superclass: data umum semua konsol di tempat rental
public class Konsol {
    protected String nama;
    protected int tarifPerJam;
    protected boolean dipakai;
    private static int jumlahKonsol = 0; // static: dihitung untuk semua object

    public Konsol() {
        this("Konsol", 5000);
    }

    public Konsol(String nama, int tarifPerJam) {
        this.nama = nama;
        this.tarifPerJam = tarifPerJam;
        this.dipakai = false;
        jumlahKonsol++;
    }

    public String getNama() {
        return nama;
    }

    public boolean isDipakai() {
        return dipakai;
    }

    public static int getJumlahKonsol() {
        return jumlahKonsol;
    }

    public void mulai() {
        dipakai = true;
    }

    public void selesai() {
        dipakai = false;
    }

    public int hitungBiaya(int jam) {
        return jam * tarifPerJam;
    }

    public String info() {
        String status = dipakai ? "DIPAKAI" : "kosong";
        return String.format("%-8s | %-12s | %-7s", nama, "Rp" + tarifPerJam + "/jam", status);
    }
}
