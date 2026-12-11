package id.ac.polinema.sidripp.model;

public class Produk {

    private int idProduct;
    private String kodeSku;
    private String namaBarang;
    private int hargaBeli;
    private int hargaJual;
    private int stokAktual;

    public Produk() {
    }

    public Produk(int idProduc, String kodeSku, String namaBarang, int hargaBeli, int hargaJual, int stokAktual) {
        this.idProduct = idProduct;
        this.kodeSku = kodeSku;
        this.namaBarang = namaBarang;
        this.hargaBeli = hargaBeli;
        this.hargaJual = hargaJual;
        setStokAktual(stokAktual);
    }

    public int getIdProduct() {
        return idProduct;
    }

    public void setIdProduct(int idProduct) {
        this.idProduct = idProduct;
    }

    public String getKodeSku() {
        return kodeSku;
    }

    public void setKodeSku(String kodeSku) {
        this.kodeSku = kodeSku;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }

    public int getHargaBeli() {
        return hargaBeli;
    }

    public void setHargaBeli(int hargaBeli) {
        this.hargaBeli = hargaBeli;;
    }

    public int getHargaJual() {
        return hargaJual;
    }

    public void setHargaJual(int hargaJual) {
        this.hargaJual = hargaJual;
    }

    public int getStokAktual() {
        return stokAktual;
    }

    public void setStokAktual(int stokAktual) {
        if (stokAktual < 0) {
            throw new IllegalArgumentException("Stok aktual tidak boleh bernilai negatif.");
        }
        this.stokAktual = stokAktual;
    }

    @Override
    public String toString() {
        return kodeSku + " - " + namaBarang + " (Stok: " + stokAktual + ")";
    }
}
