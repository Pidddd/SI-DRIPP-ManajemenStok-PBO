package id.ac.polinema.sidripp.repository;

import id.ac.polinema.sidripp.model.AktivitasStok;
import java.sql.SQLException;
import java.util.List;

public interface MutasiRepository {
    void save(AktivitasStok aktivitas) throws SQLException;
    List<AktivitasStok> findAll() throws SQLException;
    List<AktivitasStok> findAll(String keyword) throws SQLException;
    void updateKeterangan(int idMutasi, String keteranganBaru) throws SQLException;
    void batalkanMutasi(int idMutasi) throws SQLException;
}
