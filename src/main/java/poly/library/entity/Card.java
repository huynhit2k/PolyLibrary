/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.library.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entity đại diện cho bảng TheThuVien
 */
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class Card {
    private Integer MaThe;       // MaThe INT NOT NULL
    private String MaDocGia;     // MaDocGia NVARCHAR(20) NOT NULL
    private int TrangThai;       // TrangThai INT NOT NULL (0: Khóa, 1: Hoạt động)

    public Integer getMaThe() {
        return MaThe;
    }

    public String getMaDocGia() {
        return MaDocGia;
    }

    public int getTrangThai() {
        return TrangThai;
    }
}

