package id.ac.polinema.sidripp.repository;

import id.ac.polinema.sidripp.config.DatabaseConnection;
import id.ac.polinema.sidripp.model.Produk;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import  java.util.List;
import java.util.Map;

public class ProdukRepository {
    
    public Map<Integer, Produk> getAllAsMap() throws SQLException {
        Map<Integer, Produk> mapProduk = new LinkedHashMap<>();
        String sql = "select id_product, kode_sku, nama_barang, harga_beli, harga_jual, stok_aktual " 
                            + "from products order by id_product asc"; 
            
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Produk p = mapRow(rs);
                    mapProduk.put(p.getIdProduct(), p);
                }
        }
        return mapProduk;
    }
    
    public List<Produk> searchProduk(String keyword) throws SQLException {
        List<Produk> list = new ArrayList<>();
        String sql = "select id_product, kode_sku, nama_barang, harga_beli, harga_jual, stok_aktual "
                            + "from products where nama_barang ilike ? or kode_sku ilike ? order by id_product asc";
        String pola = "%" + keyword + "%";
            
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, pola);
                ps.setString(2, pola);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        list.add(mapRow(rs));
                    }
                }
        }
        return list;
    }
    
    public Produk findById(int idProduct) throws SQLException {
        String sql = "select id_product, kode_sku, nama_barang, harga_beli, harga_jual, stok_aktual "
                        + "from products where id_product = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, idProduct);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            return mapRow(rs);
                        }
                    }
        }
        return null;
    }
    
    public void updateStok (Connection conn, int idProduct, int stokBaru) throws SQLException {
        String sql = "update products set stok_aktual = ? where id_product = ?";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, stokBaru);
            ps.setInt(2, idProduct);
            ps.executeUpdate();
        } 
    }
    
    private Produk mapRow(ResultSet rs) throws SQLException {
        return new Produk(
                rs.getInt("id_product"),
                rs.getString("kode_sku"),
                rs.getString("nama_barang"),
                rs.getInt("harga_beli"),
                rs.getInt("harga_jual"),
                rs.getInt("stok_aktual")
        );
    }
}
