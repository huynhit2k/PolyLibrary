/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.library.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;


/**
 *
 * @author DELL
 */
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category {
    private String MaLoai;
    private String TenLoai;
    
    public String getMaLoai() {
        return MaLoai;
    }

    public void setMaLoai(String id) {
        this.MaLoai = id;
    }

    public String getTenLoai() {
        return TenLoai;
    }

    public void setTenLoai(String name) {
        this.TenLoai = name;
    }
}
