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

    public void tampilKonsol() {
        for (int i = 0; i < daftarKonsol.size(); i++) {
            System.out.println((i + 1) + ". " + daftarKonsol.get(i).info());
        }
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

    // Method overloading: cari konsol berdasarkan nomor
    public Konsol cari(int nomor) {
        if (nomor >= 1 && nomor <= daftarKonsol.size()) {
            return daftarKonsol.get(nomor - 1);
        }
        return null;
    }

    // Method overloading: cari konsol berdasarkan nama
    public Konsol cari(String nama) {
        for (Konsol k : daftarKonsol) {
            if (k.getNama().equalsIgnoreCase(nama)) {
                return k;
            }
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

        konsol.mulai();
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
            konsol.selesai();
            System.out.println(konsol.getNama() + " sekarang kosong.");
        } else {
            System.out.println(konsol.getNama() + " memang sedang kosong.");
        }
    }

    public int getPendapatan() {
        return pendapatan;
    }
}
