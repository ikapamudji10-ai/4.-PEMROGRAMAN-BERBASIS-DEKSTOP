import java.util.ArrayList;
import java.util.Scanner;
import java.text.DecimalFormat;

public class Main {
    // Menyimpan daftar menu menggunakan ArrayList (pengembangan dari Array)
    static ArrayList<Menu> daftarMenu = new ArrayList<>();
    // Menyimpan pesanan: nama menu dan jumlah pesanan
    static ArrayList<String> namaPesanan = new ArrayList<>();
    static ArrayList<Integer> jumlahPesanan = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // Inisialisasi data awal: minimal 4 makanan & 4 minuman
        daftarMenu.add(new Menu("Nasi Goreng", 25000, "makanan"));
        daftarMenu.add(new Menu("Ayam Bakar", 30000, "makanan"));
        daftarMenu.add(new Menu("Soto Ayam", 22000, "makanan"));
        daftarMenu.add(new Menu("Mie Goreng", 20000, "makanan"));
        daftarMenu.add(new Menu("Es Teh Manis", 5000, "minuman"));
        daftarMenu.add(new Menu("Es Jeruk", 7000, "minuman"));
        daftarMenu.add(new Menu("Kopi Susu", 12000, "minuman"));
        daftarMenu.add(new Menu("Jus Alpukat", 15000, "minuman"));

        // Menu utama aplikasi
        while (true) { // Perulangan agar program terus berjalan
            System.out.println("\n===== APLIKASI RESTORAN =====");
            System.out.println("1. Menu Pelanggan (Pemesanan)");
            System.out.println("2. Menu Pemilik (Kelola Menu)");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            int pilihan = input.nextInt();
            input.nextLine(); // Membersihkan sisa input

            // Struktur keputusan: switch-case
            switch (pilihan) {
                case 1:
                    menuPelanggan();
                    break;
                case 2:
                    menuPemilik();
                    break;
                case 3:
                    System.out.println("Terima kasih telah menggunakan aplikasi!");
                    System.exit(0); // Menutup program
                    break;
                default:
                    System.out.println("Pilihan tidak valid, silakan coba lagi.");
            }
        }
    }

    // =============== BAGIAN PELANGGAN ===============
    static void menuPelanggan() {
        while (true) {
            System.out.println("\n===== MENU PELANGGAN =====");
            tampilkanDaftarMenu();
            System.out.println("\nKetik 'selesai' jika sudah selesai memesan.");
            inputPesanan();
            hitungDanCetakStruk();
            // Kembali ke menu utama setelah selesai
            break;
        }
    }

    // Menampilkan menu dikelompokkan berdasarkan kategori
    static void tampilkanDaftarMenu() {
        System.out.println("\n--- KATEGORI MAKANAN ---");
        // Perulangan for-each
        for (Menu item : daftarMenu) {
            if (item.getKategori().equalsIgnoreCase("makanan")) {
                System.out.println("- " + item.getNama() + " : Rp " + item.getHarga());
            }
        }
        System.out.println("\n--- KATEGORI MINUMAN ---");
        for (Menu item : daftarMenu) {
            if (item.getKategori().equalsIgnoreCase("minuman")) {
                System.out.println("- " + item.getNama() + " : Rp " + item.getHarga());
            }
        }
    }

    // Menerima input pesanan hingga ketik 'selesai'
    static void inputPesanan() {
        while (true) {
            System.out.print("Masukkan nama menu yang dipesan: ");
            String nama = input.nextLine();
            if (nama.equalsIgnoreCase("selesai")) {
                break; // Keluar dari perulangan
            }

            // Cek apakah menu ada di daftar
            boolean ada = false;
            for (Menu item : daftarMenu) {
                if (item.getNama().equalsIgnoreCase(nama)) {
                    ada = true;
                    System.out.print("Masukkan jumlah pesanan: ");
                    int jumlah = input.nextInt();
                    input.nextLine();
                    namaPesanan.add(nama);
                    jumlahPesanan.add(jumlah);
                    System.out.println("Pesanan ditambahkan!");
                    break;
                }
            }

            // Jika menu tidak ditemukan
            if (!ada) {
                System.out.println("Menu tidak tersedia! Silakan masukkan nama yang benar.");
            }
        }
    }

    // Menghitung biaya dan mencetak struk lengkap
    static void hitungDanCetakStruk() {
        double totalAwal = 0;
        boolean adaMinuman = false;

        // Hitung total harga awal
        for (int i = 0; i < namaPesanan.size(); i++) {
            String nama = namaPesanan.get(i);
            int jumlah = jumlahPesanan.get(i);
            double harga = 0;
            String kategori = "";

            // Cari harga dan kategori menu
            for (Menu item : daftarMenu) {
                if (item.getNama().equalsIgnoreCase(nama)) {
                    harga = item.getHarga();
                    kategori = item.getKategori();
                    break;
                }
            }
            totalAwal += harga * jumlah;
            if (kategori.equalsIgnoreCase("minuman")) {
                adaMinuman = true;
            }
        }

        // Variabel untuk perhitungan
        double diskon = 0;
        boolean promoBeliSatuGratisSatu = false;

        // Aturan diskon & promo
        if (totalAwal > 100000) {
            diskon = totalAwal * 0.1; // Diskon 10%
        }
        if (totalAwal > 50000 && adaMinuman) {
            promoBeliSatuGratisSatu = true;
        }

        double biayaPajak = totalAwal * 0.1; // Pajak 10%
        double biayaPelayanan = 20000;
        double totalAkhir = totalAwal - diskon + biayaPajak + biayaPelayanan;

        // Cetak Struk
        System.out.println("\n==================== STRUK PEMBELIAN ====================");
        System.out.println("DAFTAR PESANAN:");
        for (int i = 0; i < namaPesanan.size(); i++) {
            System.out.println("- " + namaPesanan.get(i) + " x" + jumlahPesanan.get(i));
        }
        System.out.println("----------------------------------------------------------");
        System.out.printf("Total Harga Awal  : Rp %.2f\n", totalAwal);

        // Tampilkan diskon jika ada
        if (diskon > 0) {
            System.out.printf("Potongan Diskon   : Rp %.2f (-10%%)\n", diskon);
        }
        // Tampilkan promo jika ada
        if (promoBeliSatuGratisSatu) {
            System.out.println("PROMO: Beli 1 Gratis 1 untuk kategori Minuman (berlaku)!");
            // Logika sederhana: kurangi jumlah 1 untuk minuman pertama
            for (int i = 0; i < namaPesanan.size(); i++) {
                for (Menu item : daftarMenu) {
                    if (item.getNama().equalsIgnoreCase(namaPesanan.get(i)) && item.getKategori().equalsIgnoreCase("minuman")) {
                        jumlahPesanan.set(i, jumlahPesanan.get(i) - 1);
                        break;
                    }
                }
            }
        }

        System.out.printf("Biaya Pajak (10%%) : Rp %.2f\n", biayaPajak);
        System.out.printf("Biaya Pelayanan   : Rp %.2f\n", biayaPelayanan);
        System.out.println("==========================================================");
        System.out.printf("TOTAL BAYAR       : Rp %.2f\n", totalAkhir);
        System.out.println("==========================================================");

        // Kosongkan pesanan setelah selesai
        namaPesanan.clear();
        jumlahPesanan.clear();
    }

    // =============== BAGIAN PEMILIK ===============
    static void menuPemilik() {
        while (true) {
            System.out.println("\n===== MENU PEMILIK =====");
            System.out.println("1. Tambah Menu Baru");
            System.out.println("2. Ubah Harga Menu");
            System.out.println("3. Hapus Menu");
            System.out.println("4. Kembali ke Menu Utama");
            System.out.print("Pilih menu: ");
            int pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    tambahMenu();
                    break;
                case 2:
                    ubahMenu();
                    break;
                case 3:
                    hapusMenu();
                    break;
                case 4:
                    return; // Kembali ke menu utama
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }

    static void tambahMenu() {
        System.out.print("Masukkan nama menu baru: ");
        String nama = input.nextLine();
        System.out.print("Masukkan harga: ");
        double harga = input.nextDouble();
        input.nextLine();
        System.out.print("Masukkan kategori (makanan/minuman): ");
        String kat = input.nextLine();

        // Konfirmasi
        System.out.print("Yakin ingin menambahkan menu ini? (Ya/Tidak): ");
        String konfirmasi = input.nextLine();
        if (konfirmasi.equalsIgnoreCase("Ya")) {
            daftarMenu.add(new Menu(nama, harga, kat));
            System.out.println("Menu berhasil ditambahkan!");
        } else {
            System.out.println("Penambahan dibatalkan.");
        }
    }

    static void ubahMenu() {
        tampilkanDaftarMenu();
        System.out.print("Masukkan nama menu yang ingin diubah: ");
        String namaCari = input.nextLine();
        boolean ketemu = false;

        for (Menu item : daftarMenu) {
            if (item.getNama().equalsIgnoreCase(namaCari)) {
                ketemu = true;
                System.out.print("Masukkan harga baru: ");
                double hargaBaru = input.nextDouble();
                input.nextLine();
                System.out.print("Yakin ingin mengubah? (Ya/Tidak): ");
                String konfirmasi = input.nextLine();
                if (konfirmasi.equalsIgnoreCase("Ya")) {
                    item.setHarga(hargaBaru);
                    System.out.println("Harga berhasil diubah!");
                }
                break;
            }
        }
        if (!ketemu) System.out.println("Menu tidak ditemukan.");
    }

    static void hapusMenu() {
        tampilkanDaftarMenu();
        System.out.print("Masukkan nama menu yang ingin dihapus: ");
        String namaCari = input.nextLine();
        boolean ketemu = false;

        for (int i = 0; i < daftarMenu.size(); i++) {
            if (daftarMenu.get(i).getNama().equalsIgnoreCase(namaCari)) {
                ketemu = true;
                System.out.print("Yakin ingin menghapus? (Ya/Tidak): ");
                String konfirmasi = input.nextLine();
                if (konfirmasi.equalsIgnoreCase("Ya")) {
                    daftarMenu.remove(i);
                    System.out.println("Menu berhasil dihapus!");
                }
                break;
            }
        }
        if (!ketemu) System.out.println("Menu tidak ditemukan.");
    }
}
}