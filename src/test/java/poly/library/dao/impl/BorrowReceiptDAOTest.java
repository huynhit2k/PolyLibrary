import org.junit.jupiter.api.*;
import poly.library.dao.BorrowReceiptDAO;
import poly.library.dao.impl.BorrowReceiptDAOImpl;
import poly.library.entity.BorrowReceipt;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class BorrowReceiptDAOTest {

    BorrowReceiptDAO dao;

    @BeforeEach
    void setUp() {
        dao = new BorrowReceiptDAOImpl();
    }

    @Test
    void testCreate() {
        BorrowReceipt br = new BorrowReceipt();
        br.setMaThe(1);
        br.setNgayMuon(new Date());
        br.setHanTra(new Date());
        br.setTrangThai(0);
        br.setNhanVien("admin");

        BorrowReceipt result = dao.create(br);
        assertNotNull(result);
    }

    @Test
    void testFindById() {
        BorrowReceipt br = dao.findById(1L);
        assertNotNull(br);
    }

    @Test
    void testFindServicingByCardId() {
        BorrowReceipt br = dao.findServicingByCardId(1);
        assertNotNull(br);
        assertEquals(0, br.getTrangThai());
    }
}
