package id.ac.polinema.sidripp.model;

import java.sql.Timestamp;

public class StokMasuk extends AktivitasStok {

    private int jumlahMasuk;

    public StokMasuk(Produk produk, User user, int jumlahMasuk, String keterangan) {
        super(produk, user, produk.getStokAktual(), keterangan);
        this.jumlahMasuk = jumlahMasuk;
        this.status = "AKTIF";
        this.stokSesudah = hitungStokBaru();
    }

    public StokMasuk(int idMutasi, Produk produk, User user, int stokSebelum, int stokSesudah, int jumlahMasuk, String keterangan, String status, Timestamp tanggalMutasi) {
        super(idMutasi, produk, user, stokSebelum, stokSesudah, keterangan, status, tanggalMutasi);
        this.jumlahMasuk = jumlahMasuk;
    }

    public int getJumlahMasuk() {
        return jumlahMasuk;
    }

    public void setJumlahMasuk(int jumlahMasuk) {
        this.jumlahMasuk = jumlahMasuk;
    }

    @Override
    public int hitungStokBaru() {
        return stokSebelum + jumlahMasuk;
    }

    @Override
    public String getJenisAktivitas() {
        return "STOK_MASUK";
    }

    @Override
    public int getJumlah() {
        return jumlahMasuk;
    }

    @Override
    public String getInfoPerubahan() {
        return "+" + jumlahMasuk;
    }
}
