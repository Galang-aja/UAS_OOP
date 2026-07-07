/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import config.DBConnection;
import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author Dicky
 */
public class UserDAO {
     public User login(String username, String password) {

        User user = null;

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM user WHERE username=? AND password=?";

            System.out.println("SQL = " + sql);
            System.out.println("Username = " + username);
            System.out.println("Password = " + password);

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println("LOGIN BERHASIL");

            user = new User();

            user.setIdUser(rs.getInt("id_user"));
            user.setUsername(rs.getString("username"));
            user.setPassword(rs.getString("password"));
            user.setNama(rs.getString("nama"));
            user.setRole(rs.getString("role"));

        } else {

            System.out.println("LOGIN GAGAL - DATA TIDAK DITEMUKAN");

            }
        } catch (SQLException e) {
            e.printStackTrace();
            }

        return user;
        }

    
    }
