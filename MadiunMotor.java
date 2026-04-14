public class MadiunMotor extends LayananTransportasi {
    public MadiunMotor(String namaDriver, double jarak, double saldoUser) {
        super(namaDriver, jarak, saldoUser);
    }

    @Override
    public double hitungTarif() {
        return jarak * 2500;
    }

    public void prosesTransaksi() {
        System.out.println("=== Transaksi oleh Mohamad Malik Fajar Baihaqi - 254311011 ==="); 
        
        double totalTarif = hitungTarif();
        if (saldoUser >= totalTarif) { 
            System.out.println("Detail Transaksi (Motor):");
            System.out.println("Driver     : " + namaDriver);
            System.out.println("Jarak      : " + jarak + " km");
            System.out.println("Total Bayar: Rp " + totalTarif);
            System.out.println("Sisa Saldo : Rp " + (saldoUser - totalTarif));
        } else {
            System.out.println("Gagal: Saldo tidak mencukupi untuk perjalanan ini!"); 
        }
        System.out.println("");
    }
}