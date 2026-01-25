package poly.library.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import poly.library.dao.BookDAO;
import poly.library.entity.Book;
import poly.library.util.XJdbc;
import poly.library.util.XQuery;

/**
 *
 * @author DELL
 */
public class BookDAOImpl implements BookDAO {

    String createSql = "INSERT INTO Sach(MaSach, TenSach, TacGia, NhaXuatBan, Gia, SoLuong, ViTri, TinhTrang, HinhAnh, MaLoai) "
                     + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    String updateSql = "UPDATE Sach SET TenSach=?, TacGia=?, NhaXuatBan=?, Gia=?, SoLuong=?, ViTri=?, TinhTrang=?, HinhAnh=?, MaLoai=? WHERE MaSach=?";

    String deleteSql = "DELETE FROM Sach WHERE MaSach=?";

    String findAllSql = "SELECT s.*, l.TenLoai AS TenLoai "
                      + "FROM Sach s "
                      + "JOIN LoaiSach l ON s.MaLoai = l.MaLoai";

    String findByIdSql = "SELECT s.*, l.TenLoai AS TenLoai "
                       + "FROM Sach s "
                       + "JOIN LoaiSach l ON s.MaLoai = l.MaLoai "
                       + "WHERE s.MaSach=?";

    String findByCategoryIdSql = "SELECT s.*, l.TenLoai AS TenLoai "
                               + "FROM Sach s "
                               + "JOIN LoaiSach l ON s.MaLoai = l.MaLoai "
                               + "WHERE s.MaLoai = ?";

    @Override
    public List<Book> findByCategoryId(String categoryId) {
        List<Book> list = new ArrayList<>();
        try (
            Connection con = XJdbc.openConnection();
            PreparedStatement ps = con.prepareStatement(findByCategoryIdSql);
        ) {
            ps.setString(1, categoryId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Book book = new Book();
                book.setMaSach(rs.getString("MaSach"));
                book.setTenSach(rs.getString("TenSach"));
                book.setTacGia(rs.getString("TacGia"));
                book.setNhaXuatBan(rs.getString("NhaXuatBan"));
                book.setGia(rs.getFloat("Gia"));
                book.setSoLuong(rs.getInt("SoLuong"));
                book.setViTri(rs.getString("ViTri"));
                book.setTinhTrang(rs.getBoolean("TinhTrang"));
                book.setHinhAnh(rs.getString("HinhAnh"));
                book.setMaLoai(rs.getString("MaLoai"));
                book.setTenLoai(rs.getString("TenLoai")); 
                list.add(book);
            }
        } catch (Exception e) {
        }
        return list;
    }

    @Override
    public Book create(Book entity) {
        Object[] values = {
            entity.getMaSach(),
            entity.getTenSach(),
            entity.getTacGia(),
            entity.getNhaXuatBan(),
            entity.getGia(),
            entity.getSoLuong(),
            entity.getViTri(),
            entity.isTinhTrang(),
            entity.getHinhAnh(),
            entity.getMaLoai()
        };
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }

    @Override
    public void update(Book entity) {
        Object[] values = {
            entity.getTenSach(),
            entity.getTacGia(),
            entity.getNhaXuatBan(),
            entity.getGia(),
            entity.getSoLuong(),
            entity.getViTri(),
            entity.isTinhTrang(),
            entity.getHinhAnh(),
            entity.getMaLoai(),
            entity.getMaSach()
        };
        XJdbc.executeUpdate(updateSql, values);
    }

    @Override
    public void deleteById(String id) {
        XJdbc.executeUpdate(deleteSql, id);
    }

    @Override
    public List<Book> findAll() {
        return XQuery.getBeanList(Book.class, findAllSql);
    }

    @Override
    public Book findById(String id) {
        return XQuery.getSingleBean(Book.class, findByIdSql, id);
    }

    
}
