class Mahasiswa18 {
    String nim, nama, prodi;

    // Konstruktor
    Mahasiswa18(String nim, String nama, String prodi) {
        this.nim = nim;
        this.nama = nama;
        this.prodi = prodi;
    }

    // Menampilkan data mahasiswa
    void tampilMahasiswa() {
        System.out.println("NIM: " + nim + " | Nama: " + nama + " | Prodi: " + prodi);
    }
}