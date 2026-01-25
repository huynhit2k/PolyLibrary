package poly.library.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import poly.library.dao.BorrowDetailDAO;
import poly.library.entity.BorrowDetail;
import poly.library.util.XJdbc;
import poly.library.util.XQuery;

public class BorrowDetailDAOImpl implements BorrowDetailDAO {

    String createSql = "INSERT INTO ChiTietPhieuMuon (MaPhieu, MaSach, GhiChu, SoLuong) VALUES (?, ?, ?, ?)";
    String updateSql = "UPDATE ChiTietPhieuMuon SET MaPhieu=?, MaSach=?, GhiChu=?, SoLuong=? WHERE MaChiTiet=?";
    String deleteSql = "DELETE FROM ChiTietPhieuMuon WHERE MaChiTiet=?";
    String findAllSql = "SELECT * FROM ChiTietPhieuMuon";
    String findByIdSql = "SELECT * FROM ChiTietPhieuMuon WHERE MaChiTiet=?";

    // ✅ Sửa chỗ này: JOIN để lấy TenSach
    String findByBorrowIdSql = """
SELECT 
    ctp.*, 
    s.TenSach, s.TacGia, s.NhaXuatBan, s.ViTri, s.TinhTrang,
    dg.HoTen AS TenDocGia
FROM ChiTietPhieuMuon ctp
JOIN Sach s ON s.MaSach = ctp.MaSach
JOIN PhieuMuon pm ON pm.MaPhieu = ctp.MaPhieu
JOIN TheThuVien ttv ON ttv.MaThe = pm.MaThe
JOIN DocGia dg ON dg.MaDocGia = ttv.MaDocGia
WHERE ctp.MaPhieu = ?
""";


    String findByBookIdSql = "SELECT * FROM ChiTietPhieuMuon WHERE MaSach=?";

    @Override
    public void updateGhiChu(long maChiTiet, String ghiChu) {
        String sql = "UPDATE ChiTietPhieuMuon SET GhiChu = ? WHERE MaChiTiet = ?";
        try (
                Connection conn = XJdbc.openConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);) {
            stmt.setString(1, ghiChu);
            stmt.setLong(2, maChiTiet);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace(); // hoặc log lỗi
        }
    }


    @Override
    public List<BorrowDetail> findByBorrowId(Long maPhieu) {
        return XQuery.getBeanList(BorrowDetail.class, findByBorrowIdSql, maPhieu);
    }

    @Override
    public List<BorrowDetail> findByBookId(String maSach) {
        return XQuery.getBeanList(BorrowDetail.class, findByBookIdSql, maSach);
    }

    @Override
    public BorrowDetail create(BorrowDetail entity) {
        Object[] values = {
            entity.getMaPhieu(),
            entity.getMaSach(),
            entity.getGhiChu(),
            entity.getSoLuong()
        };
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }

    @Override
    public void update(BorrowDetail entity) {
        Object[] values = {
            entity.getMaPhieu(),
            entity.getMaSach(),
            entity.getGhiChu(),
            entity.getSoLuong(),
            entity.getMaChiTiet()
        };
        XJdbc.executeUpdate(updateSql, values);
    }

    @Override
    public void deleteById(Long id) {
        XJdbc.executeUpdate(deleteSql, id);
    }

    @Override
    public List<BorrowDetail> findAll() {
        return XQuery.getBeanList(BorrowDetail.class, findAllSql);
    }

    @Override
    public BorrowDetail findById(Long id) {
        return XQuery.getSingleBean(BorrowDetail.class, findByIdSql, id);
    }

    @Override
    public List<BorrowDetail> selectByBorrowId(Object id) {
        return XQuery.getBeanList(BorrowDetail.class, findByBorrowIdSql, id);
    }
}
