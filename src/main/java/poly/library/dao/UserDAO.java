/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package poly.library.dao;

import poly.library.entity.User;

/**
 *
 * @author DELL
 */
public interface UserDAO extends CrudDAO<User, String>{
    User findById(String username);
}
