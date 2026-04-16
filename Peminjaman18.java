class Peminjaman18 {
    Mahasiswa18 mhs; // Relasi ke Mahasiswa18
    Buku18 buku;     // Relasi ke Buku18
    int lamaPinjam, terlambat, denda;
    int batasPinjam = 5;

    Peminjaman18(Mahasiswa18 mhs, Buku18 buku, int lamaPinjam) {
        this.mhs = mhs;
        this.buku = buku;
        this.lamaPinjam = lamaPinjam;
        hitungDenda();
    }

    // Menghitung denda secara otomatis
    void hitungDenda() {
        if (lamaPinjam > batasPinjam) {
            terlambat = lamaPinjam - batasPinjam;
            denda = terlambat * 2000;
        } else {
            terlambat = 0;
            denda = 0;
        }
    }

    // Menampilkan data peminjaman
    void tampilPeminjaman() {
        System.out.printf("%-7s %-15s | Lama: %-2d | Terlambat: %-2d | Denda: %-5d\n", 
            mhs.nama, buku.judul, lamaPinjam, terlambat, denda);
    }
}