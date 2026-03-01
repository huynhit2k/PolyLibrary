import org.junit.jupiter.api.*;
import poly.library.dao.BookDAO;
import poly.library.dao.impl.BookDAOImpl;
import poly.library.entity.Book;

import static org.junit.jupiter.api.Assertions.*;

public class BookDAOTest {

    BookDAO dao;

    @BeforeEach
    void setUp() {
        dao = new BookDAOImpl();
    }

    @Test
    void testCreate() {
        Book b = new Book();
        b.setMaSach("S01");
        b.setTenSach("Java cơ bản");
        b.setMaLoai("TL01");
        b.setSoLuong(10);

        Book result = dao.create(b);
        assertNotNull(result);
    }

    @Test
    void testFindById() {
        Book book = dao.findById("S01");
        assertNotNull(book);
    }

    @Test
    void testFindByCategoryId() {
        assertTrue(dao.findByCategoryId("TL01").size() > 0);
    }

    @Test
    void testUpdate() {
        Book book = dao.findById("S01");
        book.setTenSach("Java nâng cao");
        dao.update(book);

        Book updated = dao.findById("S01");
        assertEquals("Java nâng cao", updated.getTenSach());
    }
}
