package rentalps;

import java.util.Scanner;

public class Main {

    // Membersihkan layar terminal supaya tampilan menu rapi
    static void bersihkanLayar() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    // Membaca input angka, kalau yang diketik bukan angka diminta ulang
    static int bacaAngka(Scanner input, String label) {
        System.out.print(label);
        while (!input.hasNextInt()) {
            input.next();
            System.out.print("Harus angka, ulangi: ");
        }
        int angka = input.nextInt();
        input.nextLine();
        return angka;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        RentalPS rental = new RentalPS();

        // data awal
        rental.tambahKonsol(new PS4("PS4-01", 2));
        rental.tambahKonsol(new PS4("PS4-02", 2));
        rental.tambahKonsol(new PS5("PS5-01", false));
        rental.tambahKonsol(new PS5("PS5-VIP", true));
        rental.tambahPelanggan(new Pelanggan("Dhika", true));

        int pilihan;
        do {
            bersihkanLayar();
            System.out.println("==============================");
            System.out.println("       RENTAL PLAYSTATION     ");
            System.out.println("==============================");
            System.out.println(" 1. Lihat daftar konsol");
            System.out.println(" 2. Daftar pelanggan baru");
            System.out.println(" 3. Lihat pelanggan");
            System.out.println(" 4. Sewa konsol");
            System.out.println(" 5. Selesai main");
            System.out.println(" 6. Total pendapatan");
            System.out.println(" 0. Keluar");
            System.out.println("------------------------------");
            pilihan = bacaAngka(input, "Pilih: ");
            System.out.println();

            switch (pilihan) {
                case 1:
                    rental.tampilKonsol();
                    System.out.println("\nJumlah konsol: " + Konsol.getJumlahKonsol());
                    break;
                case 2:
                    System.out.print("Nama          : ");
                    String nama = input.nextLine();
                    System.out.print("Member? (y/n) : ");
                    String jawab = input.nextLine();
                    Pelanggan baru;
                    if (jawab.equalsIgnoreCase("y")) {
                        baru = new Pelanggan(nama, true);
                    } else {
                        baru = new Pelanggan(nama);
                    }
                    rental.tambahPelanggan(baru);
                    System.out.println("\nTerdaftar dengan ID " + baru.getId());
                    break;
                case 3:
                    rental.tampilPelanggan();
                    break;
                case 4:
                    rental.tampilKonsol();
                    System.out.println();
                    Konsol k = rental.cari(bacaAngka(input, "Nomor konsol     : "));
                    Pelanggan p = rental.cariPelanggan(bacaAngka(input, "ID pelanggan     : "));
                    int jam = bacaAngka(input, "Lama main (jam)  : ");
                    if (k == null || p == null) {
                        System.out.println("\nKonsol atau pelanggan tidak ditemukan.");
                    } else {
                        rental.sewa(k, p, jam);
                    }
                    break;
                case 5:
                    System.out.print("Nama konsol (contoh PS4-01): ");
                    Konsol selesai = rental.cari(input.nextLine());
                    if (selesai == null) {
                        System.out.println("Konsol tidak ditemukan.");
                    } else {
                        rental.selesaiMain(selesai);
                    }
                    break;
                case 6:
                    System.out.println("Pendapatan hari ini: Rp" + rental.getPendapatan());
                    break;
                case 0:
                    System.out.println("Sampai jumpa.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }

            if (pilihan != 0) {
                System.out.print("\nTekan Enter untuk kembali ke menu...");
                input.nextLine();
            }
        } while (pilihan != 0);

        input.close();
    }
}
