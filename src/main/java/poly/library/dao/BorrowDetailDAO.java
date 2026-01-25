/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package poly.library.dao;

import java.util.List;
import poly.library.entity.BorrowDetail;

/**
 *
 * @author DELL
 */
public interface BorrowDetailDAO extends CrudDAO<BorrowDetail, Long>{
    List<BorrowDetail> findByBorrowId(Long billId);
    List<BorrowDetail> findByBookId(String drinkId);

    public List<BorrowDetail> selectByBorrowId(Object id);
    void updateGhiChu(long maChiTiet, String ghiChu);

}
