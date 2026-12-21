package id.ac.polinema.sidripp.repository;

import id.ac.polinema.sidripp.config.DatabaseConnection;
import id.ac.polinema.sidripp.model.AktivitasStok;
import id.ac.polinema.sidripp.model.Produk;
import id.ac.polinema.sidripp.model.StockOpname;
import id.ac.polinema.sidripp.model.StokMasuk;
import id.ac.polinema.sidripp.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MutasiRepositoryImpl implements MutasiRepository {
    private final ProdukRepository produkRepository;

    public MutasiRepositoryImpl(ProdukRepository produkRepository) {
        this.produkRepository = produkRepository;
    }

    @Override
    public void save(AktivitasStok aktivitas) throws SQLException {
        String sqlInsert = "insert into mutasi_stok "
                + "(id_product, id_user, jenis_aktivitas, jumlah, stok_sebelum, stok_sesudah, keterangan, status) "
                + "values (?, ?, ?, ?, ?, ?, ?, 'AKTIF')";

        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);

            int stokSesudah = aktivitas.hitungStokBaru();

            try (PreparedStatement ps = conn.prepareStatement(sqlInsert)) {
                ps.setInt(1, aktivitas.getProduk().getIdProduct());
                ps.setInt(2, aktivitas.getUser().getIdUser());
                ps.setString(3, aktivitas.getJenisAktivitas());
                ps.setInt(4, aktivitas.getJumlah());
                ps.setInt(5, aktivitas.getStokSebelum());
                ps.setInt(6, stokSesudah);
                ps.setString(7, aktivitas.getKeterangan());
                ps.executeUpdate();
            }

            produkRepository.updateStok(conn, aktivitas.getProduk().getIdProduct(), stokSesudah);
            conn.commit();
        } catch (SQLException ex) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rollbackEx) {
                    System.err.println("Gagal rollback: " + rollbackEx.getMessage());
                }
            }
            throw ex;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException ignored) {
                }
                DatabaseConnection.closeConnection(conn);
            }
        }
    }

    @Override
    public List<AktivitasStok> findAll() throws SQLException {
        return findAll("");
    }

    @Override
    public List<AktivitasStok> findAll(String keyword) throws SQLException {
        List<AktivitasStok> list = new ArrayList<>();
        boolean adaKeyword = keyword != null && !keyword.trim().isEmpty();

        StringBuilder sql = new StringBuilder();
        sql.append("select m.id_mutasi, m.id_product, m.id_user, m.jenis_aktivitas, m.jumlah, ")
           .append("m.stok_sebelum, m.stok_sesudah, m.keterangan, m.status, m.tanggal_mutasi, ")
           .append("p.kode_sku, p.nama_barang, p.harga_beli, p.harga_jual, p.stok_aktual, ")
           .append("u.username, u.nama_lengkap ")
           .append("from mutasi_stok m ")
           .append("join products p on m.id_product = p.id_product ")
           .append("join users u on m.id_user = u.id_user ");

        if (adaKeyword) {
            sql.append("where p.kode_sku ilike ? or p.nama_barang ilike ? ")
               .append("or m.jenis_aktivitas ilike ? or m.keterangan ilike ? ");
        }
        sql.append("order by m.id_mutasi desc");

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            if (adaKeyword) {
                String pola = "%" + keyword.trim() + "%";
                ps.setString(1, pola);
                ps.setString(2, pola);
                ps.setString(3, pola);
                ps.setString(4, pola);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Produk produk = new Produk(
                        rs.getInt("id_product"),
                        rs.getString("kode_sku"),
                        rs.getString("nama_barang"),
                        rs.getInt("harga_beli"),
                        rs.getInt("harga_jual"),
                        rs.getInt("stok_aktual")
                    );

                    User user = new User(
                        rs.getInt("id_user"),
                        rs.getString("username"),
                        "",
                        rs.getString("nama_lengkap")
                    );

                    String jenis = rs.getString("jenis_aktivitas");
                    AktivitasStok aktivitas;
                    if ("STOK_MASUK".equals(jenis)) {
                        aktivitas = new StokMasuk(
                            rs.getInt("id_mutasi"),
                            produk,
                            user,
                            rs.getInt("stok_sebelum"),
                            rs.getInt("stok_sesudah"),
                            rs.getInt("jumlah"),
                            rs.getString("keterangan"),
                            rs.getString("status"),
                            rs.getTimestamp("tanggal_mutasi")
                        );
                    } else {
                        aktivitas = new StockOpname(
                            rs.getInt("id_mutasi"),
                            produk,
                            user,
                            rs.getInt("stok_sebelum"),
                            rs.getInt("stok_sesudah"),
                            rs.getInt("jumlah"),
                            rs.getString("keterangan"),
                            rs.getString("status"),
                            rs.getTimestamp("tanggal_mutasi")
                        );
                    }
                    list.add(aktivitas);
                }
            }
        }
        return list;
    }

    @Override
    public void updateKeterangan(int idMutasi, String keteranganBaru) throws SQLException {
        String sql = "update mutasi_stok set keterangan = ? where id_mutasi = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, keteranganBaru);
            ps.setInt(2, idMutasi);
            ps.executeUpdate();
        }
    }

    @Override
    public void batalkanMutasi(int idMutasi) throws SQLException {
        String sqlSelect = "select id_product, stok_sebelum, status from mutasi_stok where id_mutasi = ? for update";
        String sqlUpdateStatus = "update mutasi_stok set status = 'DIBATALKAN' where id_mutasi = ?";

        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);

            int idProduct;
            int stokSebelum;
            String status;

            try (PreparedStatement psSelect = conn.prepareStatement(sqlSelect)) {
                psSelect.setInt(1, idMutasi);
                try (ResultSet rs = psSelect.executeQuery()) {
                    if (!rs.next()) {
                        throw new SQLException("Data mutasi dengan ID #" + idMutasi + " tidak ditemukan.");
                    }
                    idProduct = rs.getInt("id_product");
                    stokSebelum = rs.getInt("stok_sebelum");
                    status = rs.getString("status");
                }
            }

            if ("DIBATALKAN".equalsIgnoreCase(status)) {
                throw new SQLException("Mutasi ini sudah dibatalkan sebelumnya.");
            }

            try (PreparedStatement psUpdate = conn.prepareStatement(sqlUpdateStatus)) {
                psUpdate.setInt(1, idMutasi);
                psUpdate.executeUpdate();
            }

            produkRepository.updateStok(conn, idProduct, stokSebelum);
            conn.commit();
        } catch (SQLException ex) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rollbackEx) {
                    System.err.println("Gagal rollback: " + rollbackEx.getMessage());
                }
            }
            throw ex;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException ignored) {
                }
                DatabaseConnection.closeConnection(conn);
            }
        }
    }
}






