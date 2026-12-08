package rentalps;

// Subclass dari Konsol, ada promo kalau main 3 jam atau lebih
public class PS5 extends Konsol {
    private boolean adaVR;

    public PS5(String nama, boolean adaVR) {
        super(nama, 12000);
        this.adaVR = adaVR;
    }

    @Override
    public int hitungBiaya(int jam) {
        int total = super.hitungBiaya(jam);
        if (jam >= 3) {
            total = total - 5000; // promo main lama
        }
        return total;
    }

    @Override
    public String info() {
        String vr = adaVR ? "ya" : "tidak";
        return "[PS5] " + super.info() + " | VR: " + vr;
    }
}
