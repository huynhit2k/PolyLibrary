/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.library.entity;

import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author DELL
 */
public class Statistic {


    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    @Data
    public static class ByCategory {

        private String loaiSach;
        private int soLuotMuon;
        private int soDauSach;
        private String sachMuonItNhat;
        private String sachMuonNhieuNhat;
    }

    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    @Data
    public static class ByUser {

        private String thuThu;
        private int soLuotMuon;
        private int soPhieuMuon;
        private Date phieuDauTien;
        private Date phieuGanNhat;
    }
}
