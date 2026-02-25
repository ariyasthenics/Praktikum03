import java.util.Scanner;

public class DosenDemo16 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah dosen: ");
        int jumlah = sc.nextInt();
        sc.nextLine();

        Dosen16[] arrayDosen = new Dosen16[jumlah];

        for (int i = 0; i < jumlah; i++) {
            System.out.println("Masukkan Data Dosen ke-" + (i + 1));

            System.out.print("Kode          : ");
            String kode = sc.nextLine();

            System.out.print("Nama          : ");
            String nama = sc.nextLine();

            System.out.print("Jenis Kelamin (P/W): ");
            String jk = sc.nextLine();
            Boolean jenisKelamin = jk.equalsIgnoreCase("P");

            System.out.print("Usia          : ");
            int usia = sc.nextInt();
            sc.nextLine();

            arrayDosen[i] = new Dosen16(kode, nama, jenisKelamin, usia);
            System.out.println("----------------------------------");
        }

        DataDosen16 data = new DataDosen16();

        data.dataSemuaDosen(arrayDosen);
        data.jumlahDosenPerJenisKelamin(arrayDosen);
        data.rerataUsiaDosenPerJenisKelamin(arrayDosen);
        data.infoDosenPalingTua(arrayDosen);
        data.infoDosenPalingMuda(arrayDosen);
    }
}