package rentalps;

// Subclass dari Konsol
public class PS4 extends Konsol {
    private int jumlahStik;

    public PS4(String nama, int jumlahStik) {
        super(nama, 7000); // panggil constructor superclass
        this.jumlahStik = jumlahStik;
    }

    @Override
    public String info() {
        return "[PS4] " + super.info() + " | stik: " + jumlahStik;
    }
}
