import java.util.Scanner;

public class Percobaan3 {

    static double hitungLaba(double saldo, int tahun) {
        if (tahun == 0) {
            return saldo; // base case
        } else {
            return 1.11 * hitungLaba(saldo, tahun - 1); // recursive call
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double saldoAwal;
        int tahun;

        System.out.print("Masukkan saldo awal: ");
        saldoAwal = sc.nextDouble();
        System.out.print("Masukkan lama investasi (tahun): ");
        tahun = sc.nextInt();

        double saldoAkhir = hitungLaba(saldoAwal, tahun);
        System.out.println("Saldo akhir: " + saldoAkhir);
    }
}
