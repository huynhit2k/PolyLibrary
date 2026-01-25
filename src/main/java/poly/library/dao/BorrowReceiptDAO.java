/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package poly.library.dao;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import poly.library.entity.BorrowReceipt;

/**
 *
 * @author DELL
 */
public interface BorrowReceiptDAO extends CrudDAO<BorrowReceipt, Long>{
    List<BorrowReceipt> findByUsername(String username);
    List<BorrowReceipt> findByCardId(Integer cardId);
    List<BorrowReceipt> findByUserAndTimeRange(String username, Date begin, Date end);
    public BorrowReceipt findServicingByCardId(Integer cardId);
    void capNhatTrangThaiVaNgayTra(String maPhieu, String trangThai, Date ngayTra) throws SQLException;
}
