public class MadiunMobil extends LayananTransportasi {
    public MadiunMobil(String namaDriver, double jarak, double saldoUser) {
        super(namaDriver, jarak, saldoUser);
    }

    @Override
    public double hitungTarif() {
        return (jarak * 5000) + hitungBiayaAdmin(); 
    }

    private double hitungBiayaAdmin() {
        return 3000 + (11 * 100);
    }

    public void prosesTransaksi() {
        System.out.println("=== Transaksi oleh Mohamad Malik Fajar Baihaqi - 254311011 ==="); 
        
        double totalTarif = hitungTarif();
        if (saldoUser >= totalTarif) { 
            System.out.println("Detail Transaksi (Mobil):");
            System.out.println("Driver     : " + namaDriver);
            System.out.println("Jarak      : " + jarak + " km");
            System.out.println("Biaya Admin: Rp " + hitungBiayaAdmin());
            System.out.println("Total Bayar: Rp " + totalTarif);
            System.out.println("Sisa Saldo : Rp " + (saldoUser - totalTarif));
        } else {
            System.out.println("Gagal: Saldo tidak mencukupi untuk perjalanan ini!"); 
        }
        System.out.println("");
    }
}