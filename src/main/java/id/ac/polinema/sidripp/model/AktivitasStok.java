package id.ac.polinema.sidripp.model;

import java.sql.Timestamp;

public abstract class AktivitasStok {
    protected int idMutasi;
    protected Produk produk;
    protected User user;
    protected int stokSebelum;
    protected int stokSesudah;
    protected String keterangan;
    protected String status;
    protected Timestamp tanggalMutasi;
    
    public AktivitasStok() {
        this.status = "AKTIF";
    }
    public AktivitasStok(Produk produk, User user, int stokSebelum, String keterangan) {
        this.produk = produk;
        this.user = user;
        this.stokSebelum = stokSebelum;
        this.keterangan = keterangan;
        this.status = "AKTIF";
    }
    public AktivitasStok(int idMutasi, Produk produk, User user, int stokSebelum, int stokSesudah,
            String keterangan, String status, Timestamp tanggalMutasi){
        this.idMutasi = idMutasi;
        this.produk = produk;
        this.user = user;
        this.stokSebelum = stokSebelum;
        this.stokSesudah = stokSesudah;
        this.keterangan = keterangan;
        this.status = status;
        this.tanggalMutasi = tanggalMutasi;
    }
    public abstract int hitungStokBaru();
    public abstract String getJenisAktivitas();
    public abstract int getJumlah();
    public abstract String getInfoPerubahan();
    
    public int getIdMutasi(){
        return idMutasi;
    }
    public void setIdMutasi(int idMutasi){
        this.idMutasi = idMutasi;
    }
    public Produk getProduk(){
        return produk;
    }
    public void setProduk(Produk produk){
        this.produk = produk;
    }
    public User getUser(){
        return user;
    }
    public void setUser(User user){
        this.user = user;
    }
    public int getStokSebelum(){
        return stokSebelum;
    }
    public void setStokSebelum(int stokSebelum){
        this.stokSebelum = stokSebelum;
    }
    public int getStokSesudah(){
        return stokSesudah;
    }
    public void setStokSesudah(int stokSesudah){
        this.stokSesudah = stokSesudah;
    }
    public String getKeterangan(){
        return keterangan;
    }
    public void setKeterangan(String keterangan){
        this.keterangan = keterangan;
    }
    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status = status;
    }
    public Timestamp getTanggalMutasi(){
        return tanggalMutasi;
    }
    public void setTanggalMutasi (Timestamp tanggalMutasi){
        this.tanggalMutasi = tanggalMutasi;
    }
}
