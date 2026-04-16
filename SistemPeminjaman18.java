import java.util.Scanner;

public class SistemPeminjaman18 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Inisialisasi Data Mahasiswa18
        Mahasiswa18[] daftarMhs = {
            new Mahasiswa18("22001", "Andi", "Teknik Informatika"),
            new Mahasiswa18("22002", "Budi", "Teknik Informatika"),
            new Mahasiswa18("22003", "Citra", "Sistem Informasi Bisnis")
        };

        // Inisialisasi Data Buku18
        Buku18[] daftarBuku = {
            new Buku18("B001", "Algoritma", 2020),
            new Buku18("B002", "Basis Data", 2019),
            new Buku18("B003", "Pemrograman", 2021),
            new Buku18("B004", "Fisika", 2024)
        };

        // Inisialisasi Data Peminjaman18
        Peminjaman18[] dataPinjam = {
            new Peminjaman18(daftarMhs[0], daftarBuku[0], 7),
            new Peminjaman18(daftarMhs[1], daftarBuku[1], 3),
            new Peminjaman18(daftarMhs[2], daftarBuku[2], 10),
            new Peminjaman18(daftarMhs[2], daftarBuku[3], 6),
            new Peminjaman18(daftarMhs[0], daftarBuku[1], 4)
        };

        int menu;
        do {
            System.out.println("\n=== SISTEM PEMINJAMAN RUANG BACA JTI (No Absen 18) ===");
            System.out.println("1. Tampilkan Mahasiswa");
            System.out.println("2. Tampilkan Buku");
            System.out.println("3. Tampilkan Peminjaman");
            System.out.println("4. Urutkan Berdasarkan Denda (Terbesar)");
            System.out.println("5. Cari Berdasarkan NIM");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            menu = input.nextInt();

            switch (menu) {
                case 1:
                    System.out.println("\nDaftar Mahasiswa:");
                    for (Mahasiswa18 m : daftarMhs) m.tampilMahasiswa();
                    break;
                case 2:
                    System.out.println("\nDaftar Buku:");
                    for (Buku18 b : daftarBuku) b.tampilBuku();
                    break;
                case 3:
                    System.out.println("\nData Peminjaman:");
                    for (Peminjaman18 p : dataPinjam) p.tampilPeminjaman();
                    break;
                case 4:
                    // Insertion Sort (Descending berdasarkan denda)
                    for (int i = 1; i < dataPinjam.length; i++) {
                        Peminjaman18 temp = dataPinjam[i];
                        int j = i - 1;
                        while (j >= 0 && dataPinjam[j].denda < temp.denda) {
                            dataPinjam[j + 1] = dataPinjam[j];
                            j--;
                        }
                        dataPinjam[j + 1] = temp;
                    }
                    System.out.println("\nSetelah diurutkan (Denda terbesar):");
                    for (Peminjaman18 p : dataPinjam) p.tampilPeminjaman();
                    break;
                case 5:
                    // Sequential Search (Berdasarkan NIM)
                    System.out.print("Masukkan NIM: ");
                    String cari = input.next();
                    boolean found = false;
                    System.out.println("Hasil Pencarian:");
                    for (Peminjaman18 p : dataPinjam) {
                        if (p.mhs.nim.equalsIgnoreCase(cari)) {
                            p.tampilPeminjaman();
                            found = true;
                        }
                    }
                    if (!found) System.out.println("Data NIM " + cari + " tidak ditemukan.");
                    break;
            }
        } while (menu != 0);

        System.out.println("Program Selesai.");
    }
}