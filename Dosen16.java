public class Dosen16 {
    String kode;
    String nama;
    Boolean jenisKelamin; 
    int usia;

    public Dosen16(String kode, String nama, Boolean jenisKelamin, int usia) {
        this.kode = kode;
        this.nama = nama;
        this.jenisKelamin = jenisKelamin;
        this.usia = usia;
    }

    String getJenisKelamin() {
        return jenisKelamin ? "Pria" : "Wanita";
    }
}