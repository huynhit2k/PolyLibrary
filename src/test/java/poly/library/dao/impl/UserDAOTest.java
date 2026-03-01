import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import poly.library.dao.UserDAO;
import poly.library.dao.impl.UserDAOImpl;
import poly.library.entity.User;

import static org.junit.jupiter.api.Assertions.*;

public class UserDAOTest {

    UserDAO dao;

    @BeforeEach
    void setUp() {
        dao = new UserDAOImpl();
    }

    @Test
    void testCreate() {
        User u = new User();
        u.setTenDangNhap("test01");
        u.setMatKhau("123");
        u.setHoTen("Test User");
        u.setKichHoat(true);
        u.setQuanLy(false);

        User result = dao.create(u);
        assertNotNull(result);
    }

    @Test
    void testFindById() {
        User user = dao.findById("test01");
        assertNotNull(user);
    }

    @Test
    void testFindAll() {
        assertTrue(dao.findAll().size() > 0);
    }

    @Test
    void testUpdate() {
        User u = dao.findById("test01");
        u.setHoTen("Updated User");
        dao.update(u);

        User updated = dao.findById("test01");
        assertEquals("Updated User", updated.getHoTen());
    }
}
