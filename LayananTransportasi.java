public abstract class LayananTransportasi {

    protected String namaDriver;
    protected double jarak;
    protected double saldoUser;

    public LayananTransportasi(String namaDriver, double jarak, double saldoUser) {
        if (jarak > 0) {
            this.jarak = jarak;
        } else if (jarak == 0) {
            throw new IllegalArgumentException("ERROR: Jarak tidak boleh 0");
        } else {
            this.jarak = 1;
        }

        this.namaDriver = namaDriver;
        this.saldoUser = saldoUser;
    }

    public abstract double hitungTarif();
}