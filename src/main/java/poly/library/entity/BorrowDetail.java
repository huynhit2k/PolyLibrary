package poly.library.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entity ánh xạ bảng ChiTietPhieuMuon
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BorrowDetail {
    private long maChiTiet;      // BIGINT IDENTITY
    private long maPhieu;        // FK -> PhieuMuon.MaPhieu
    private String maSach;       // FK -> Sach.MaSach
    private String ghiChu;       // NVARCHAR(255)
    private int soLuong;         // INT

    // Optional: thêm tên sách để hiển thị
    private String tenSach;
    private String tacGia;
    private String nhaXuatBan;
    private String viTri;
    
     // ✅ Thêm tên độc giả
    private String tenDocGia;
}
