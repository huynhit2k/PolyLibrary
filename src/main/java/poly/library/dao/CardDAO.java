/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package poly.library.dao;

import poly.library.entity.Card;


/**
 *
 * @author DELL
 */
public interface CardDAO extends CrudDAO<Card, Integer>{
    Integer findCardIdByReaderId(String maDocGia);
    String findReaderNameByCardId(int maThe);
}
