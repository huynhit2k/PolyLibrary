/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.library.dao.impl;





import java.sql.ResultSet;
import java.util.List;
import poly.library.dao.CardDAO;
import poly.library.entity.Card;
import poly.library.util.XJdbc;
import poly.library.util.XQuery;

/**
 * DAO cho bảng TheThuVien
 */
public class CardDAOImpl implements CardDAO {
    String createSql = "INSERT INTO TheThuVien(MaThe, MaDocGia, TrangThai) VALUES (?, ?, ?)";
    String updateSql = "UPDATE TheThuVien SET MaDocGia = ?, TrangThai = ? WHERE MaThe = ?";
    String deleteSql = "DELETE FROM TheThuVien WHERE MaThe = ?";
    String findAllSql = "SELECT * FROM TheThuVien";
    String findByIdSql = "SELECT * FROM TheThuVien WHERE MaThe = ?";

    @Override
    public Card create(Card entity) {
        Object[] values = {
            entity.getMaThe(),
            entity.getMaDocGia(),
            entity.getTrangThai()
        };
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }

    @Override
    public void update(Card entity) {
        Object[] values = {
            entity.getMaDocGia(),
            entity.getTrangThai(),
            entity.getMaThe()
        };
        XJdbc.executeUpdate(updateSql, values);
    }

    @Override
    public void deleteById(Integer id) {
        XJdbc.executeUpdate(deleteSql, id);
    }

    @Override
    public List<Card> findAll() {
        return XQuery.getBeanList(Card.class, findAllSql);
    }

    @Override
    public Card findById(Integer id) {
        return XQuery.getSingleBean(Card.class, findByIdSql, id);
    }
/*
    @Override
    public Integer findCardIdByReaderId(String maDocGia) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
*/
    @Override
    public String findReaderNameByCardId(int maThe) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Integer findCardIdByReaderId(String maDocGia) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    

}
