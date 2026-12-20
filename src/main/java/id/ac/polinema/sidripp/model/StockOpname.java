package id.ac.polinema.sidripp.model;

import java.sql.Timestamp;

public class StockOpname extends AktivitasStok {
    private int stokFisik;
    
    public StockOpname(Produk produk, User user, int stokFisik, String keterangan){
        super(produk, user, produk.getStokAktual(), keterangan);
        this.stokFisik = stokFisik;
        this.status = "AKTIF";
        this.stokSesudah = hitungStokBaru();
    }
    public StockOpname(int idMutasi, Produk produk, User user, int stokSebelum, int stokSesudah, int stokFisik, String keterangan, String status, Timestamp tanggalMutasi){
        super(idMutasi, produk, user, stokSebelum, stokSesudah, keterangan, status, tanggalMutasi);
        this.stokFisik = stokFisik;
    }
    public int getStokFisik(){
        return stokFisik;
    }
    public void setStokFisik(int stokFisik){
        this.stokFisik = stokFisik;
    }
    public int getSelisih(){
        return stokFisik - stokSebelum;
    }
    @Override
    public int hitungStokBaru(){
        return stokFisik;
    }
    @Override
    public String getJenisAktivitas(){
        return "STOCK_OPNAME";
    }
    @Override
    public int getJumlah(){
        return stokFisik;
    }
    @Override
    public String getInfoPerubahan(){
        int selisih = getSelisih();
        return "Fisik" + stokFisik + " (" + (selisih >= 0 ? "+" + selisih : selisih) + ")";
    }
}
