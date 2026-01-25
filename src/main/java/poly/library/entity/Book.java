package poly.library.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entity đại diện cho bảng Sach
 */
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class Book {
    private String maSach;           // MaSach NVARCHAR(20) NOT NULL
    private String tenSach;          // TenSach NVARCHAR(100) NOT NULL
    private String tacGia;           // TacGia NVARCHAR(100)
    private String nhaXuatBan;       // NhaXuatBan NVARCHAR(100)
    private double gia;              // Gia FLOAT NOT NULL
    private int soLuong;             // SoLuong INT NOT NULL
    private String viTri;            // ViTri NVARCHAR(50)
    private String tinhTrang;        // TinhTrang NVARCHAR(50)
    
    @Builder.Default
    private String hinhAnh = "product.png"; // HinhAnh NVARCHAR(100)
    
    private String maLoai;           // MaLoai NVARCHAR(20) NOT NULL
    private String tenLoai;          // không có trong bảng nhưng thường dùng để JOIN => TenLoai

    // Getter/Setter cho tenLoai (tùy ý nếu cần ánh xạ từ JOIN)
    public String getTenLoai() {
        return tenLoai;
    }

    public void setTenLoai(String tenLoai) {
        this.tenLoai = tenLoai;
    }
    
    public boolean isTinhTrang() {
        return "Còn".equalsIgnoreCase(tinhTrang);
    }

    public void setTinhTrang(boolean tinhTrang) {
        this.tinhTrang = tinhTrang ? "Còn" : "Hết";
    }

}
