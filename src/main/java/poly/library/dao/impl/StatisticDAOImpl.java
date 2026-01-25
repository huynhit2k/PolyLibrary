/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.library.dao.impl;

import java.util.Date;
import java.util.List;
import poly.library.dao.StatisticDAO;
import poly.library.entity.Statistic.ByCategory;
import poly.library.entity.Statistic.ByUser;
import poly.library.util.XJdbc;
import poly.library.util.XQuery;

/**
 *
 * @author DELL
 */
public class StatisticDAOImpl implements StatisticDAO{
    
    // Thống kê theo loại sách: tên loại, số lượt mượn, số đầu sách, sách mượn ít nhất/nhiều nhất
    @Override
    public List<ByCategory> getByCategory(Date tuNgay, Date denNgay) {
        String sql = """
            SELECT ls.TenLoai AS LoaiSach,
                   COUNT(ctpm.MaChiTiet) AS SoLuotMuon,
                   COUNT(DISTINCT s.MaSach) AS SoDauSach,
                   MIN(s.TenSach) AS SachMuonItNhat,
                   MAX(s.TenSach) AS SachMuonNhieuNhat
            FROM ChiTietPhieuMuon ctpm
                 JOIN Sach s ON s.MaSach = ctpm.MaSach
                 JOIN LoaiSach ls ON ls.MaLoai = s.MaLoai
                 JOIN PhieuMuon pm ON pm.MaPhieu = ctpm.MaPhieu
            WHERE pm.NgayMuon BETWEEN ? AND ?
            GROUP BY ls.TenLoai
            ORDER BY SoLuotMuon DESC
        """;
        return XQuery.getBeanList(ByCategory.class, sql, tuNgay, denNgay);
    }

    // Thống kê theo nhân viên (thủ thư): họ tên, số lượt mượn xử lý, số phiếu, ngày đầu/cuối
    @Override
    public List<ByUser> getByUser(Date tuNgay, Date denNgay) {
        String sql = """
            SELECT nv.HoTen AS ThuThu,
                   COUNT(ctpm.MaChiTiet) AS SoLuotMuon,
                   COUNT(DISTINCT pm.MaPhieu) AS SoPhieuMuon,
                   MIN(pm.NgayMuon) AS PhieuDauTien,
                   MAX(pm.NgayMuon) AS PhieuGanNhat
            FROM PhieuMuon pm
                 JOIN ChiTietPhieuMuon ctpm ON ctpm.MaPhieu = pm.MaPhieu
                 JOIN NhanVien nv ON nv.TenDangNhap = pm.NhanVien
            WHERE pm.NgayMuon BETWEEN ? AND ?
            GROUP BY nv.HoTen
            ORDER BY SoLuotMuon DESC
        """;
        return XQuery.getBeanList(ByUser.class, sql, tuNgay, denNgay);
    }
  
    @Override
    public int countTotalCopies() {
        String sql = "SELECT SUM(SoLuong) FROM Sach";
        try (var rs = XJdbc.executeQuery(sql)) {  
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public int countBorrowedCopies() {
        String sql = """
        SELECT SUM(ct.SoLuong)
        FROM ChiTietPhieuMuon ct
        JOIN PhieuMuon pm ON ct.MaPhieu = pm.MaPhieu
        WHERE pm.NgayTra IS NULL
    """;
        try (var rs = XJdbc.executeQuery(sql)) {  
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }






}
