/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package poly.library.controller;

/**
 *
 * @author DELL
 */
public interface HistoryController {
    void open(); // hiển thị bill theo khoảng thời gian Hôm nay
    void fillBorrowReceipts() ; // tải và hiển thị bill theo khoảng thời gian lọc
    void showBorrowReceiptJDialog(); // mở cửa số phiếu mượn sách
    void selectTimeRange(); // chọn khoảng thời gian
}
