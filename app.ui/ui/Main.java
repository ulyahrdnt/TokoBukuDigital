package ui;

import logic.TokoService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        TokoService toko = new TokoService();

        int pilih;

        do {

            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║ SISTEM MANAJEMEN TOKO BUKU DIGITAL  ║");
            System.out.println("╚══════════════════════════════════════╝");

            System.out.println("1. Daftar Buku");
            System.out.println("2. Beli Buku");
            System.out.println("3. Laporan Stok");
            System.out.println("4. Keluar");

            System.out.print("Pilih Menu : ");
            pilih = input.nextInt();

            switch (pilih) {

                case 1:
                    toko.tampilkanBuku();
                    break;

                case 2:

                    System.out.print("Masukkan Kode Buku : ");
                    String kode = input.next();

                    System.out.print("Jumlah Beli : ");
                    int jumlah = input.nextInt();

                    toko.beliBuku(kode, jumlah);

                    break;

                case 3:
                    toko.laporanStok();
                    break;

                case 4:
                    System.out.println("\nTerima kasih...");
                    break;

                default:
                    System.out.println("Menu tidak tersedia!");
            }

        } while (pilih != 4);

        input.close();
    }
}