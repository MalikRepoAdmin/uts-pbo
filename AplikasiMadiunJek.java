import java.util.ArrayList;
import java.util.List;

public class AplikasiMadiunJek {
    public static void main(String[] args) {
        List<LayananTransportasi> daftarLayanan = new ArrayList<>();

        daftarLayanan.add(new MadiunMotor("Bangkit", 5.0, 20000));
        daftarLayanan.add(new MadiunMobil("Krisna", 10.0, 100000));
        daftarLayanan.add(new MadiunMotor("Radit", -2.0, 5000)); 

        for (LayananTransportasi layanan : daftarLayanan) {
            if (layanan instanceof MadiunMotor) {
                ((MadiunMotor) layanan).prosesTransaksi();
            } else if (layanan instanceof MadiunMobil) {
                ((MadiunMobil) layanan).prosesTransaksi();
            }
        }

        daftarLayanan.add(new MadiunMotor("Wijdan", 0.0, 5000)); 
    }
}