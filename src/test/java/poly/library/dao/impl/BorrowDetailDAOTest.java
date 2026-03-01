import org.junit.jupiter.api.*;
import poly.library.dao.BorrowDetailDAO;
import poly.library.dao.impl.BorrowDetailDAOImpl;
import poly.library.entity.BorrowDetail;

import static org.junit.jupiter.api.Assertions.*;

public class BorrowDetailDAOTest {

    BorrowDetailDAO dao;

    @BeforeEach
    void setUp() {
        dao = new BorrowDetailDAOImpl();
    }

    @Test
    void testCreate() {
        BorrowDetail bd = new BorrowDetail();
        bd.setMaPhieu(1L);
        bd.setMaSach("S01");
        bd.setSoLuong(1);

        BorrowDetail result = dao.create(bd);
        assertNotNull(result);
    }

    @Test
    void testFindByBorrowId() {
        assertTrue(dao.findByBorrowId(1L).size() > 0);
    }

    @Test
    void testFindById() {
        BorrowDetail bd = dao.findById(1L);
        assertNotNull(bd);
    }
}
