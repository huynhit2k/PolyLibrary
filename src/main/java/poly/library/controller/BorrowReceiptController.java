/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package poly.library.controller;

import poly.library.entity.BorrowReceipt;

/**
 *
 * @author DELL
 */
public interface BorrowReceiptController extends CrudController<BorrowReceipt>{
    void fillBorrowDetails(); // tải và hiển thị chi tiết phiếu
    void selectTimeRange(); // xử lý chọn khoảng thời gian trong cboTimeRanges
    void setBill(BorrowReceipt borrowReceipt); // truyền bill vào cửa sổ để hiển thị
    void open(); // Hiển thị bill
    void close(); // Xóa bill nếu ko chứa đồ uống nào
    void showBookJDialog(); // Hiển thị cửa sổ bổ sung đồ uống vào bill
    void removeBooks(); // Xóa đồ uống khỏi bill
    void updateQuantity(); // Thay đổi số lượng đồ uống
    void checkout(); // Thanh toán
    void cancel(); // Hủy bill
}
