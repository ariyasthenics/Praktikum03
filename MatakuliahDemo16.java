import java.util.Scanner;
public class MatakuliahDemo16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String kode, nama, dummy;
        int sks, jumlahJam;
        System.out.print("Masukkan jumlah matakuliah: ");
        dummy = sc.nextLine();
        int jumlahMatakuliah = Integer.parseInt(dummy);
        
        Matakuliah16[] arrayOfMatakuliah = new Matakuliah16[jumlahMatakuliah];

        for (int i = 0; i < jumlahMatakuliah; i++) {
            System.out.println("\nMasukkan Data Matakuliah ke-" + (i + 1));
            System.out.print("Kode       : ");
            kode = sc.nextLine();
            System.out.print("Nama       : ");
            nama = sc.nextLine();
            System.out.print("SKS        : ");
            dummy = sc.nextLine();
            sks = Integer.parseInt(dummy);
            System.out.print("Jumlah Jam : ");
            dummy = sc.nextLine();
            jumlahJam = Integer.parseInt(dummy);

            arrayOfMatakuliah[i] = new Matakuliah16();
            arrayOfMatakuliah[i].tambahData(kode, nama, sks, jumlahJam);
        }
      
        System.out.println("\n===== DATA MATAKULIAH =====");
        for (int i = 0; i < jumlahMatakuliah; i++) {
            System.out.println("Data Matakuliah ke-" + (i + 1));
            arrayOfMatakuliah[i].cetakInfo();
            System.out.println("==========================");
        }

        sc.close();
    }
}