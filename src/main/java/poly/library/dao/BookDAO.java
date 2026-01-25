/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package poly.library.dao;

import java.util.List;
import poly.library.entity.Book;
/**
 *
 * @author DELL
 */
public interface BookDAO extends CrudDAO<Book, String>{
    List<Book> findByCategoryId(String categoryId);
    // Trong BookDAO
    //Book findById(Long maSach);
    void update(Book book);

}
