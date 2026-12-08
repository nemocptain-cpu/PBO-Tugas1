package rentalps;

import java.util.ArrayList;

public class RentalPS {
    private ArrayList<Konsol> daftarKonsol = new ArrayList<>();
    private ArrayList<Pelanggan> daftarPelanggan = new ArrayList<>();
    private int pendapatan = 0;

    public void tambahKonsol(Konsol k) {
        daftarKonsol.add(k);
    }

    public void tambahPelanggan(Pelanggan p) {
        daftarPelanggan.add(p);
    }

    // Method overloading: tampilkan semua konsol
    public void tampilKonsol() {
        for (int i = 0; i < daftarKonsol.size(); i++) {
            System.out.println((i + 1) + ". " + daftarKonsol.get(i).info());
        }
    }

    // Method overloading: tampilkan konsol yang kosong saja atau yang dipakai saja
    public void tampilKonsol(boolean dipakai) {
        for (int i = 0; i < daftarKonsol.size(); i++) {
            Konsol k = daftarKonsol.get(i);
            if (k.isDipakai() == dipakai) {
                System.out.println((i + 1) + ". " + k.info());
            }
        }
    }

    public int jumlahDipakai() {
        int jumlah = 0;
        for (Konsol k : daftarKonsol) {
            if (k.isDipakai()) {
                jumlah++;
            }
        }
        return jumlah;
    }

    public void tampilPelanggan() {
        if (daftarPelanggan.isEmpty()) {
            System.out.println("Belum ada pelanggan.");
            return;
        }
        for (Pelanggan p : daftarPelanggan) {
            System.out.println(p.info());
        }
    }

    public Konsol cari(int nomor) {
        if (nomor >= 1 && nomor <= daftarKonsol.size()) {
            return daftarKonsol.get(nomor - 1);
        }
        return null;
    }

    public Pelanggan cariPelanggan(int id) {
        for (Pelanggan p : daftarPelanggan) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    // Diskon member 10%. Parameter int dikirim by value, hasil lewat return
    public int hitungDiskon(int total, boolean member) {
        if (member) {
            return total / 10;
        }
        return 0;
    }

    // Object dikirim sebagai parameter (by reference), jadi isinya ikut berubah
    public void sewa(Konsol konsol, Pelanggan pelanggan, int jam) {
        if (konsol.isDipakai()) {
            System.out.println("Gagal: " + konsol.getNama() + " sedang dipakai.");
            return;
        }
        if (jam <= 0) {
            System.out.println("Gagal: jumlah jam tidak valid.");
            return;
        }
        int total = konsol.hitungBiaya(jam);
        int diskon = hitungDiskon(total, pelanggan.isMember());
        int bayar = total - diskon;

        konsol.mulai(pelanggan);
        pelanggan.tambahJam(jam);
        pendapatan += bayar;

        System.out.println();
        System.out.println("=========== STRUK ===========");
        System.out.println("Pelanggan : " + pelanggan.getNama());
        System.out.println("Konsol    : " + konsol.getNama() + " (" + jam + " jam)");
        System.out.println("-----------------------------");
        System.out.println("Biaya     : Rp" + total);
        System.out.println("Diskon    : Rp" + diskon);
        System.out.println("Bayar     : Rp" + bayar);
        System.out.println("=============================");
    }

    public void selesaiMain(Konsol konsol) {
        if (konsol.isDipakai()) {
            String nama = konsol.getPemakai().getNama();
            konsol.selesai();
            System.out.println(nama + " selesai main di " + konsol.getNama() + ". Konsol sekarang kosong.");
        } else {
            System.out.println(konsol.getNama() + " tidak sedang dipakai.");
        }
    }

    public int getPendapatan() {
        return pendapatan;
    }
}
