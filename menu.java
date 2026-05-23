public class Menu {
     // Deklarasi variabel dengan tipe data yang sesuai
    String Nama;       // Menyimpan nama menu
    double Harga;      // Menyimpan harga menu
    String Kategori;   // Menyimpan kategori: "Makanan" atau "Minuman"

    // Konstruktor: Fungsi yang dijalankan saat objek Menu dibuat
    public Menu(String Nama, double Harga, String Kategori) {
        // Kata kunci 'this' digunakan untuk merujuk pada atribut kelas saat ini
        this.Nama = Nama;
        this.Harga = Harga;
        this.Kategori = Kategori;
    }
    // Metode untuk mengambil nama menu
    public String getNama() {
        return Nama;
    }
    // Metode untuk mengambil harga menu
    public double getHarga() {
        return Harga;
    }
    // Metode untuk mengambil kategori menu
    public String getKategori() {
        return Kategori;
    }
}