package poly.library.controller;

import poly.library.entity.Book;
import poly.library.entity.BorrowReceipt;

/**
 * Giao diện điều khiển cho chức năng quản lý sách
 */
public interface BookController extends CrudController<Book> {
    void fillCategories();          // hiển thị danh mục loại sách
    void chooseFile();              // chọn file ảnh cho sách
    
    void setBorrowReceipt(BorrowReceipt receipt); // nhận phiếu mượn từ giao diện khác
    void open();                    // hiển thị danh mục và danh sách sách
    void fillBooks();              // tải và hiển thị sách từ CSDL
    void addBookToReceipt();       // thêm sách vào phiếu mượn
}
