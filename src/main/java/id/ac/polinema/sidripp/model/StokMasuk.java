package id.ac.polinema.sidripp.model;

import java.sql.Timestamp;

public class StokMasuk extends AktivitasStok {
    private int jumlahMasuk;
    
    public StokMasuk(Produk produk, User user, int jumlahMasuk, String keterangan){
        super(produk, user, produk.getStokAktual(), keterangan);
        this.jumlahMasuk = jumlahMasuk;
        this.status = "AKTIF";
        this.stokSesudah = hitungStokBaru();
    }

    public StokMasuk(int aInt, Produk produk, User user, int aInt0, int aInt1, int aInt2, String string, String string0, Timestamp timestamp) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    public int getJumlahMasuk(){
        return jumlahMasuk;
    }
    public void setJumlahMasuk(int jumlahMasuk){
        this.jumlahMasuk = jumlahMasuk;
    }
    @Override
    public int hitungStokBaru(){
        return stokSebelum + jumlahMasuk;
    }
    @Override
    public String getJenisAktivitas(){
        return "STOK_MASUK";
    }
    @Override
    public int getJumlah(){
        return jumlahMasuk;
    }
    @Override
    public String getInfoPerubahan(){
        return "+" + jumlahMasuk;
    }
}
