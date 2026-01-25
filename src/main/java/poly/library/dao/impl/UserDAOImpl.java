package poly.library.dao.impl;

import java.sql.ResultSet;
import java.util.List;
import poly.library.dao.UserDAO;
import poly.library.entity.User;
import poly.library.util.XJdbc;
import poly.library.util.XQuery;

public class UserDAOImpl implements UserDAO {

    // Đổi tên bảng thành "NhanVien" và cột cho đúng
    String createSql = "INSERT INTO NhanVien (TenDangNhap, MatKhau, KichHoat, HoTen, AnhDaiDien, QuanLy) VALUES (?, ?, ?, ?, ?, ?)";
    String updateSql = "UPDATE NhanVien SET MatKhau=?, KichHoat=?, HoTen=?, AnhDaiDien=?, QuanLy=? WHERE TenDangNhap=?";
    String deleteSql = "DELETE FROM NhanVien WHERE TenDangNhap=?";
    String findAllSql = "SELECT * FROM NhanVien";
    String findByIdSql = "SELECT * FROM NhanVien WHERE TenDangNhap=?";

    @Override
    public User create(User entity) {
        Object[] values = {
            entity.getTenDangNhap(),        // -> TenDangNhap
            entity.getMatKhau(),        // -> MatKhau
            entity.isKichHoat(),          // -> KichHoat
            entity.getHoTen(),        // -> HoTen
            entity.getAnhDaiDien(),           // -> AnhDaiDien
            entity.isQuanLy()           // -> QuanLy
        };
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }

    @Override
    public void update(User entity) {
        Object[] values = {
            entity.getMatKhau(),        // -> MatKhau
            entity.isKichHoat(),          // -> KichHoat
            entity.getHoTen(),        // -> HoTen
            entity.getAnhDaiDien(),           // -> AnhDaiDien
            entity.isQuanLy(),          // -> QuanLy
            entity.getTenDangNhap()         // -> WHERE TenDangNhap
        };
        XJdbc.executeUpdate(updateSql, values);
    }

    @Override
    public void deleteById(String id) {
        XJdbc.executeUpdate(deleteSql, id);
    }

    @Override
    public List<User> findAll() {
        return XQuery.getBeanList(User.class, findAllSql);
    }

    @Override
    public User findById(String id) {
        try (ResultSet rs = XJdbc.query(findByIdSql, id)) {
            if (rs.next()) {
                User user = new User();
                user.setTenDangNhap(rs.getString("TenDangNhap"));
                user.setMatKhau(rs.getString("MatKhau"));
                user.setKichHoat(rs.getBoolean("KichHoat"));
                user.setHoTen(rs.getString("HoTen"));
                user.setAnhDaiDien(rs.getString("AnhDaiDien"));
                user.setQuanLy(rs.getBoolean("QuanLy"));
                return user;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
