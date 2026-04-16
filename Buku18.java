class Buku18 {
    String kodeBuku, judul;
    int tahunTerbit;

    // Konstruktor
    Buku18(String kode, String judul, int tahun) {
        this.kodeBuku = kode;
        this.judul = judul;
        this.tahunTerbit = tahun;
    }

    // Menampilkan data buku
    void tampilBuku() {
        System.out.println("Kode: " + kodeBuku + " | Judul: " + judul + " | Tahun: " + tahunTerbit);
    }
}