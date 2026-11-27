
import java.util.Scanner;

public class PembayaranDemo {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah pembelian: Rp");
        double jumlah = input.nextDouble();

        MetodePembayaran[] daftar = {
                new Tunai(),
                new KartuKredit(),
                new EWallet(),
                new KartuKredit()
        };

        double totalTermurah = Double.MAX_VALUE;
        String metodeTermurah = "";

        System.out.println("\n===== HASIL PEMBAYARAN =====");

        for (MetodePembayaran m : daftar) {
            m.prosesPembayaran(jumlah);

            double cashback = 0;

            if (m instanceof BisaCashback) {
                BisaCashback c = (BisaCashback) m;
                cashback = c.hitungCashback(jumlah);
                System.out.println("Cashback: Rp" + cashback);
            } else {
                System.out.println("Cashback: Rp0");
            }

            double totalBersih =
                    jumlah + m.hitungBiayaAdmin(jumlah) - cashback;

            System.out.println("Total setelah cashback: Rp" + totalBersih);
            System.out.println("--------------------------");

            if (totalBersih < totalTermurah) {
                totalTermurah = totalBersih;
                metodeTermurah = m.namaMetode;
            }
        }

        System.out.println("Metode paling murah: " + metodeTermurah);
        System.out.println("Total paling murah: Rp" + totalTermurah);

        input.close();
    }
}
