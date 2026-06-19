package data;

public class Buku {

    private String kode;
    private String judul;
    private double harga;
    private int stok;

    public Buku(String kode, String judul, double harga, int stok) {
        this.kode = kode;
        this.judul = judul;
        this.harga = harga;
        this.stok = stok;
    }

    public String getKode() {
        return kode;
    }

    public String getJudul() {
        return judul;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }
}