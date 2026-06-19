package logic;

import data.Buku;
import data.Database;

import java.util.List;

public class TokoService {

    public void tampilkanBuku() {

        System.out.println("\n====================================================");
        System.out.println("                    DAFTAR BUKU");
        System.out.println("====================================================");

        System.out.printf("%-8s %-25s %-12s %-5s\n",
                "Kode", "Judul", "Harga", "Stok");

        for (Buku b : Database.getDaftarBuku()) {

            System.out.printf("%-8s %-25s Rp%-10.0f %-5d\n",
                    b.getKode(),
                    b.getJudul(),
                    b.getHarga(),
                    b.getStok());
        }
    }

    public Buku cariBuku(String kode) {

        for (Buku b : Database.getDaftarBuku()) {

            if (b.getKode().equalsIgnoreCase(kode)) {
                return b;
            }
        }

        return null;
    }

    public void beliBuku(String kode, int jumlah) {

        Buku buku = cariBuku(kode);

        if (buku == null) {
            System.out.println("Buku tidak ditemukan!");
            return;
        }

        if (jumlah > buku.getStok()) {
            System.out.println("Stok tidak mencukupi!");
            return;
        }

        double subtotal = buku.getHarga() * jumlah;
        double diskon = subtotal * 0.10;
        double total = subtotal - diskon;

        buku.setStok(buku.getStok() - jumlah);

        System.out.println("\n=================================");
        System.out.println("DETAIL TRANSAKSI");
        System.out.println("=================================");
        System.out.println("Judul      : " + buku.getJudul());
        System.out.println("Jumlah     : " + jumlah);
        System.out.println("Subtotal   : Rp" + subtotal);
        System.out.println("Diskon 10% : Rp" + diskon);
        System.out.println("---------------------------------");
        System.out.println("Total      : Rp" + total);
        System.out.println("=================================");
        System.out.println("Pembelian berhasil!");
        System.out.println("Sisa stok : " + buku.getStok());
    }

    public void laporanStok() {

        int totalStok = 0;

        System.out.println("\n=================================");
        System.out.println("LAPORAN STOK");
        System.out.println("=================================");

        for (Buku b : Database.getDaftarBuku()) {

            System.out.println(
                    b.getKode() + " - "
                    + b.getJudul()
                    + " : "
                    + b.getStok());

            totalStok += b.getStok();
        }

        System.out.println("---------------------------------");
        System.out.println("Total Stok : " + totalStok);
    }
}