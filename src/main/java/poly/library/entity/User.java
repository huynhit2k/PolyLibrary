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
 *
 * @author DELL
 */
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data

public class User {
    private String TenDangNhap;
    private String MatKhau;
    private boolean KichHoat;
    private String HoTen;
    private String AnhDaiDien;
    private boolean QuanLy;
}

