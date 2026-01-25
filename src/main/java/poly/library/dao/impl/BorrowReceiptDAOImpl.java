/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.library.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import poly.library.dao.BorrowReceiptDAO;
import poly.library.entity.BorrowReceipt;
import poly.library.util.XAuth;
import poly.library.util.XJdbc;
import poly.library.util.XQuery;

/**
 *
 * @author DELL
 */
public class BorrowReceiptDAOImpl implements BorrowReceiptDAO {
    String createSql = "INSERT INTO PhieuMuon (MaThe, NgayMuon, HanTra, NgayTra, TrangThai, NhanVien) VALUES (?, ?, ?, ?, ?, ?)";
    String updateSql = "UPDATE PhieuMuon SET MaThe=?, NgayMuon=?, HanTra=?, NgayTra=?, TrangThai=?, NhanVien=? WHERE MaPhieu=?";
    String deleteSql = "DELETE FROM PhieuMuon WHERE MaPhieu=?";
    String findAllSql = "SELECT * FROM PhieuMuon";
    String findByIdSql = "SELECT * FROM PhieuMuon WHERE MaPhieu=?";
    String findByNhanVienSql = "SELECT * FROM PhieuMuon WHERE NhanVien=?";
    String findByCardIdSql = "SELECT * FROM PhieuMuon WHERE MaThe=?";

    @Override
    public List<BorrowReceipt> findByUsername(String username) {
        return XQuery.getBeanList(BorrowReceipt.class, findByNhanVienSql, username);
    }

    @Override
    public List<BorrowReceipt> findByCardId(Integer cardId) {
        return XQuery.getBeanList(BorrowReceipt.class, findByCardIdSql, cardId);
    }

    @Override
    public BorrowReceipt create(BorrowReceipt entity) {
        Object[] values = {
            entity.getMaThe(),
            entity.getNgayMuon(),
            entity.getHanTra(),
            entity.getNgayTra(),
            entity.getTrangThai(),
            entity.getNhanVien()
        };
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }

    @Override
    public void update(BorrowReceipt entity) {
        Object[] values = {
            entity.getMaThe(),
            entity.getNgayMuon(),
            entity.getHanTra(),
            entity.getNgayTra(),
            entity.getTrangThai(),
            entity.getNhanVien(),
            entity.getMaPhieu()
        };
        XJdbc.executeUpdate(updateSql, values);
    }

    @Override
    public void deleteById(Long id) {
        XJdbc.executeUpdate(deleteSql, id);
    }

    @Override
    public List<BorrowReceipt> findAll() {
        return XQuery.getBeanList(BorrowReceipt.class, findAllSql);
    }

    @Override
    public BorrowReceipt findById(Long id) {
        return XQuery.getSingleBean(BorrowReceipt.class, findByIdSql, id);
    }

    @Override
    public BorrowReceipt findServicingByCardId(Integer cardId) {
        String sql = "SELECT * FROM PhieuMuon WHERE MaThe=? AND TrangThai=0";
        BorrowReceipt borrowReceipt = XQuery.getSingleBean(BorrowReceipt.class, sql, cardId);
        if (borrowReceipt == null) {
            BorrowReceipt newBorrowReceipt = new BorrowReceipt();
            newBorrowReceipt.setMaThe(cardId);
            newBorrowReceipt.setNgayMuon(new Date());
            newBorrowReceipt.setHanTra(new Date(System.currentTimeMillis() + 7L * 24 * 60 * 60 * 1000)); // +7 ngày
            newBorrowReceipt.setTrangThai(0);
            newBorrowReceipt.setNhanVien(XAuth.user.getTenDangNhap());
            borrowReceipt = this.create(newBorrowReceipt);
        }
        return borrowReceipt;
    }

    @Override
    public List<BorrowReceipt> findByUserAndTimeRange(String username, Date begin, Date end) {
        String sql = "SELECT * FROM PhieuMuon WHERE NhanVien=? AND NgayMuon BETWEEN ? AND ?";
        return XQuery.getBeanList(BorrowReceipt.class, sql, username, begin, end);
    }
    
    public void capNhatTrangThaiVaNgayTra(String maPhieu, String trangThai, Date ngayTra) throws SQLException {
        String sql = "UPDATE PhieuMuon SET TrangThai = ?, NgayTra = ? WHERE MaPhieu = ?";
        try (Connection conn = XJdbc.openConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, trangThai);
            ps.setTimestamp(2, new java.sql.Timestamp(ngayTra.getTime()));
            ps.setString(3, maPhieu);
            ps.executeUpdate();
        }
    }
}
