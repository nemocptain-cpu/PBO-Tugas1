# Kasir Rental PlayStation

Nama: Hardhika Helmi  
NIM: 240401010104

Tugas 1 Pemrograman Berorientasi Objek (Sesi 1-5). Aplikasi konsol Java untuk mencatat penyewaan konsol PS4/PS5, menghitung biaya, diskon member, dan pendapatan.

## Cara menjalankan
```
javac rentalps/*.java
java rentalps.Main
```

## Struktur
| File | Keterangan |
|---|---|
| Konsol.java | Superclass, data umum konsol |
| PS4.java, PS5.java | Subclass (inheritance), PS5 ada promo |
| Pelanggan.java | Data pelanggan, member atau umum |
| RentalPS.java | Logika sewa, pencarian, diskon |
| Main.java | Menu program |

## Materi yang dipakai
- Class, object, method, return value, overloading: `RentalPS.cari()`
- Constructor, access modifier, package, if-else, switch, loop
- `this`, static, passing parameter by value dan by reference
- Inheritance, `super`, `protected`, override
