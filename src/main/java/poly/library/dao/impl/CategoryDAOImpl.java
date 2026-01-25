/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.library.dao.impl;

import java.util.List;
import poly.library.dao.CategoryDAO;
import poly.library.entity.Category;
import poly.library.util.XJdbc;
import poly.library.util.XQuery;

/**
 *
 * @author DELL
 */
public class CategoryDAOImpl implements CategoryDAO{
    String createSql = "INSERT INTO LoaiSach(MaLoai,TenLoai) VALUES(?, ?)";
    String updateSql = "UPDATE LoaiSach SET TenLoai=? WHERE MaLoai=?";
    String deleteSql = "DELETE FROM LoaiSach WHERE MaLoai=?";
    String findAllSql = "SELECT * FROM LoaiSach";
    String findByIdSql = "SELECT * FROM LoaiSach WHERE MaLoai=?";
    @Override
    public Category create(Category entity) {
        Object[] values = {
            entity.getMaLoai(),
            entity.getTenLoai()
        };
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }
    @Override
    public void update(Category entity) {
        Object[] values = {
            entity.getTenLoai(),
            entity.getMaLoai()
        };
        XJdbc.executeUpdate(updateSql, values);
    }
    @Override
    public void deleteById(String id) {
        XJdbc.executeUpdate(deleteSql, id);
    }
    @Override
    public List<Category> findAll() {
        return XQuery.getBeanList(Category.class, findAllSql);
    }
    @Override
    public Category findById(String id) {
        return XQuery.getSingleBean(Category.class, findByIdSql, id);
    }
}
