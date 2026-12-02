import java.util.Scanner;

public class PerpustakaanMini {
    static final int MAKS_BUKU = 20;
    static final int TERSEDIA = 0;
    static final int DIPINJAM = 1;

    static String[] judul_buku = new String[MAKS_BUKU];
    static String[] penulis_buku = new String[MAKS_BUKU];
    static int[] status_buku = new int[MAKS_BUKU];
    static int jumlah_buku = 0;

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        isiDataAwal();
        
        int pilihan;
        do {
            tampilkanMenu();
            pilihan = bacaAngka("Pilih menu (0-6): ");
            System.out.println();

            switch (pilihan) {
                case 1:
                    tambahBuku();
                    break;
                case 2:
                    tampilkanBuku();
                    break;
                case 3:
                    ubahBuku();
                    break;
                case 4:
                    hapusBuku();
                    break;
                case 5:
                    pinjamBuku();
                    break;
                case 6:
                    kembalikanBuku();
                    break;
                case 0:
                    System.out.println("Terima kasih. Program selesai.");
                    break;
                default:
                    System.out.println("[ERROR] Pilihan tidak valid. Masukkan angka 0 sampai 6.");
            }
        } while (pilihan != 0);
    }

    static void isiDataAwal() {
        judul_buku[0] = "Laskar Pelangi";
        penulis_buku[0] = "Andrea Hirata";
        status_buku[0] = TERSEDIA;

        judul_buku[1] = "Bumi Manusia";
        penulis_buku[1] = "Pramoedya Ananta Toer";
        status_buku[1] = TERSEDIA;

        judul_buku[2] = "Negeri 5 Menara";
        penulis_buku[2] = "Ahmad Fuadi";
        status_buku[2] = TERSEDIA;

        jumlah_buku = 3;
    }

    static void tampilkanMenu() {
        System.out.println("\n==============================");
        System.out.println("      PERPUSTAKAAN MINI");
        System.out.println("==============================");
        System.out.println("1. Tambah data buku");
        System.out.println("2. Tampilkan data buku");
        System.out.println("3. Ubah data buku");
        System.out.println("4. Hapus data buku");
        System.out.println("5. Peminjaman buku");
        System.out.println("6. Pengembalian buku");
        System.out.println("0. Keluar");
        System.out.println("------------------------------");
    }

    static String bacaTeks(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    static int bacaAngka(String prompt) {
        String masukan = bacaTeks(prompt);
        try {
            return Integer.parseInt(masukan.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static void cetakTabel() {
        System.out.printf("%-4s %-35s %-25s %-10s%n", "No", "Judul", "Penulis", "Status");
        System.out.println("-----------------------------------------------------------------------------");

        for (int i = 0; i < jumlah_buku; i++) {
            System.out.printf("%-4d %-35s %-25s ", i + 1, judul_buku[i], penulis_buku[i]);
            if (status_buku[i] == TERSEDIA) {
                System.out.println("Tersedia");
            } else {
                System.out.println("Dipinjam");
            }
        }

        System.out.printf("Total: %d buku (kapasitas maksimal %d)%n", jumlah_buku, MAKS_BUKU);
    }

    static int pilihBuku(String prompt) {
        if (jumlah_buku == 0) {
            System.out.println("Belum ada data buku.");
            return -1;
        }

        cetakTabel();
        System.out.println();
        int nomor = bacaAngka(prompt);

        if (nomor < 1 || nomor > jumlah_buku) {
            System.out.println("\n[ERROR] Buku tidak ditemukan. Kembali ke menu utama.");
            return -1;
        }
        return nomor - 1;
    }

    static void tambahBuku() {
        System.out.println("--- TAMBAH DATA BUKU ---");

        if (jumlah_buku >= MAKS_BUKU) {
            System.out.printf("[ERROR] Kapasitas penuh. Maksimal %d buku.%n", MAKS_BUKU);
            return;
        }

        String judul_baru = bacaTeks("Judul buku   : ");
        String penulis_baru = bacaTeks("Penulis buku : ");

        if (judul_baru.isEmpty() || penulis_baru.isEmpty()) {
            System.out.println("\n[ERROR] Judul dan penulis tidak boleh kosong. Data tidak disimpan.");
            return;
        }

        judul_buku[jumlah_buku] = judul_baru;
        penulis_buku[jumlah_buku] = penulis_baru;
        status_buku[jumlah_buku] = TERSEDIA; 
        jumlah_buku++;

        System.out.printf("%nBuku \"%s\" berhasil ditambahkan (status: Tersedia).%n", judul_baru);
    }

    static void tampilkanBuku() {
        System.out.println("--- DATA BUKU ---");

        if (jumlah_buku == 0) {
            System.out.println("Belum ada data buku.");
        } else {
            cetakTabel();
        }
    }

    static void ubahBuku() {
        System.out.println("--- UBAH DATA BUKU ---");
        System.out.println("Catatan: status buku hanya berubah lewat menu Peminjaman/Pengembalian.\n");

        int idx = pilihBuku("Masukkan nomor buku yang akan diubah: ");
        if (idx == -1) {
            return;
        }

        System.out.printf("%nData saat ini -> Judul: %s | Penulis: %s%n", judul_buku[idx], penulis_buku[idx]);
        System.out.println("(Tekan Enter tanpa mengetik apa pun untuk membiarkan data tetap)");
        
        String judul_baru = bacaTeks("Judul baru   : ");
        String penulis_baru = bacaTeks("Penulis baru : ");

        if (judul_baru.isEmpty() && penulis_baru.isEmpty()) {
            System.out.println("\nTidak ada data yang diubah.");
            return;
        }

        if (!judul_baru.isEmpty()) {
            judul_buku[idx] = judul_baru;
        }
        if (!penulis_baru.isEmpty()) {
            penulis_buku[idx] = penulis_baru;
        }

        System.out.println("\nData buku berhasil diubah.");
    }

    static void hapusBuku() {
        System.out.println("--- HAPUS DATA BUKU ---");

        int idx = pilihBuku("Masukkan nomor buku yang akan dihapus: ");
        if (idx == -1) {
            return;
        }

        if (status_buku[idx] == DIPINJAM) {
            System.out.printf("%n[PERINGATAN] Buku \"%s\" sedang dipinjam dan tidak boleh dihapus.%n", judul_buku[idx]);
            System.out.println("Kembalikan buku terlebih dahulu lewat menu Pengembalian.");
            return;
        }

        String judulDihapus = judul_buku[idx];

        for (int i = idx; i < jumlah_buku - 1; i++) {
            judul_buku[i] = judul_buku[i + 1];
            penulis_buku[i] = penulis_buku[i + 1];
            status_buku[i] = status_buku[i + 1];
        }

        judul_buku[jumlah_buku - 1] = null;
        penulis_buku[jumlah_buku - 1] = null;
        jumlah_buku--;

        System.out.printf("%nBuku \"%s\" berhasil dihapus.%n", judulDihapus);
    }

    static void pinjamBuku() {
        System.out.println("--- PEMINJAMAN BUKU ---");

        int idx = pilihBuku("Masukkan nomor buku yang akan dipinjam: ");
        if (idx == -1) {
            return;
        }

        if (status_buku[idx] == DIPINJAM) {
            System.out.printf("%n[GAGAL] Buku \"%s\" tidak dapat dipinjam karena sedang dipinjam.%n", judul_buku[idx]);
        } else {
            status_buku[idx] = DIPINJAM;
            System.out.printf("%nBuku \"%s\" berhasil dipinjam. Status sekarang: Dipinjam.%n", judul_buku[idx]);
        }
    }

    static void kembalikanBuku() {
        System.out.println("--- PENGEMBALIAN BUKU ---");

        int idx = pilihBuku("Masukkan nomor buku yang akan dikembalikan: ");
        if (idx == -1) {
            return;
        }

        if (status_buku[idx] == TERSEDIA) {
            System.out.printf("%n[GAGAL] Buku \"%s\" tidak sedang dipinjam.%n", judul_buku[idx]);
        } else {
            status_buku[idx] = TERSEDIA;
            System.out.printf("%nBuku \"%s\" berhasil dikembalikan. Status sekarang: Tersedia.%n", judul_buku[idx]);
        }
    }
}