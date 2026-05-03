import java.util.Scanner;

class Menu {
    String nama;
    int harga;
    String kategori;

    Menu(String nama, int harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
}

public class Main {

    static Menu[] daftarMenu = {
        new Menu("Nasi Goreng", 25000, "Makanan"),
        new Menu("Mie Ayam", 20000, "Makanan"),
        new Menu("Ayam Bakar", 30000, "Makanan"),
        new Menu("Nasi Padang", 35000, "Makanan"),

        new Menu("Es Teh", 10000, "Minuman"),
        new Menu("Jus Jeruk", 15000, "Minuman"),
        new Menu("Kopi Hitam", 12000, "Minuman"),
        new Menu("Soda Gembira", 18000, "Minuman")
    };

    public static void tampilMenu() {
        System.out.println("===== MENU MAKANAN =====");
        for (int i = 0; i < 4; i++) {
            System.out.println((i + 1) + ". " + daftarMenu[i].nama + " - Rp" + daftarMenu[i].harga);
        }

        System.out.println("\n===== MENU MINUMAN =====");
        for (int i = 4; i < 8; i++) {
            System.out.println((i + 1) + ". " + daftarMenu[i].nama + " - Rp" + daftarMenu[i].harga);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] pilih = new int[4];
        int[] jumlah = new int[4];

        tampilMenu();

        System.out.println("\nMasukkan maksimal 4 pesanan (0 untuk berhenti)");

        int banyakPesanan = 0;

        for (int i = 0; i < 4; i++) {
            System.out.print("Pesanan ke-" + (i + 1) + " (nomor menu): ");
            pilih[i] = input.nextInt();

            if (pilih[i] == 0) break;

            if (pilih[i] < 1 || pilih[i] > 8) {
                System.out.println("Menu tidak valid!");
                i--;
                continue;
            }

            System.out.print("Jumlah: ");
            jumlah[i] = input.nextInt();

            banyakPesanan++;
        }

        int total = 0;
        int gratisMinuman = 0;

        // Hitung total + promo
        for (int i = 0; i < banyakPesanan; i++) {
            int subtotal = daftarMenu[pilih[i] - 1].harga * jumlah[i];
            total += subtotal;

            // Promo minuman
            if (daftarMenu[pilih[i] - 1].kategori.equals("Minuman") && jumlah[i] >= 2) {
                gratisMinuman += daftarMenu[pilih[i] - 1].harga;
            }
        }

        // Syarat promo
        if (total > 50000) {
            total -= gratisMinuman;
        } else {
            gratisMinuman = 0;
        }

        int diskon = 0;
        if (total > 100000) {
            diskon = total * 10 / 100;
            total -= diskon;
        }

        int pajak = total * 10 / 100;
        int pelayanan = 20000;
        int bayar = total + pajak + pelayanan;

        // Output struk
        System.out.println("\n========= STRUK PEMBAYARAN =========");

        for (int i = 0; i < banyakPesanan; i++) {
            int subtotal = daftarMenu[pilih[i] - 1].harga * jumlah[i];
            System.out.println(daftarMenu[pilih[i] - 1].nama + " x" + jumlah[i] + " = Rp" + subtotal);
        }

        System.out.println("-----------------------------------");
        System.out.println("Subtotal        : Rp" + (total + gratisMinuman + diskon));
        System.out.println("Promo Minuman   : Rp" + gratisMinuman);
        System.out.println("Diskon 10%      : Rp" + diskon);
        System.out.println("Pajak 10%       : Rp" + pajak);
        System.out.println("Biaya Layanan   : Rp" + pelayanan);
        System.out.println("-----------------------------------");
        System.out.println("Total Bayar     : Rp" + bayar);

        input.close();
    }
}