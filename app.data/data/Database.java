package data;

import java.util.ArrayList;
import java.util.List;

public class Database {

    private static List<Buku> daftarBuku = new ArrayList<>();

    static {

        daftarBuku.add(new Buku(
                "BK001",
                "Java Programming",
                150000,
                10));

        daftarBuku.add(new Buku(
                "BK002",
                "Basis Data",
                120000,
                5));

        daftarBuku.add(new Buku(
                "BK003",
                "Algoritma",
                100000,
                8));

        daftarBuku.add(new Buku(
                "BK004",
                "Struktur Data",
                130000,
                7));

        daftarBuku.add(new Buku(
                "BK005",
                "Pemrograman Web",
                180000,
                12));
    }

    public static List<Buku> getDaftarBuku() {
        return daftarBuku;
    }
}