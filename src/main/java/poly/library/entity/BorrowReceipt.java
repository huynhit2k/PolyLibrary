package poly.library.entity;

import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entity ánh xạ bảng PhieuMuon
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BorrowReceipt {
    private Long MaPhieu;        // BIGINT IDENTITY
    private Integer MaThe;       // FK -> TheThuVien.MaThe
    private Date NgayMuon;       // DATETIME
    private Date HanTra;         // DATETIME
    private Date NgayTra;        // DATETIME NULL
    private Integer TrangThai;   // 0 = Đang mượn, 1 = Đã trả, 2 = Quá hạn
    private String NhanVien;     // FK -> NhanVien.TenDangNhap
}
