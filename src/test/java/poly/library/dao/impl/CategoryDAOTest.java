 import org.junit.jupiter.api.*;
import poly.library.dao.CategoryDAO;
import poly.library.dao.impl.CategoryDAOImpl;
import poly.library.entity.Category;

import static org.junit.jupiter.api.Assertions.*;

public class CategoryDAOTest {

    CategoryDAO dao;

    @BeforeEach
    void setUp() {
        dao = new CategoryDAOImpl();
    }

    @Test
    void testCreate() {
        Category c = new Category();
        c.setMaLoai("TL01");
        c.setTenLoai("Khoa học");

        Category result = dao.create(c);
        assertNotNull(result);
        assertEquals("TL01", result.getMaLoai());
    }

    @Test
    void testFindById() {
        Category c = dao.findById("TL01");
        assertNotNull(c);
    }

    @Test
    void testFindAll() {
        assertTrue(dao.findAll().size() > 0);
    }

    @Test
    void testUpdate() {
        Category c = dao.findById("TL01");
        c.setTenLoai("Khoa học cập nhật");
        dao.update(c);

        Category updated = dao.findById("TL01");
        assertEquals("Khoa học cập nhật", updated.getTenLoai());
    }
}
