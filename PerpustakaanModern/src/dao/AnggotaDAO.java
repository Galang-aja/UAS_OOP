/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DBConnection;
import model.Anggota;

import java.sql.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AnggotaDAO {

    private Connection conn;

    public AnggotaDAO() {

    try {
        conn = DBConnection.getConnection();
    } catch (SQLException e) {
        e.printStackTrace();
    }

}

    public boolean insert(Anggota anggota) {

        String sql = "INSERT INTO anggota(nim,nama,alamat,no_hp) VALUES(?,?,?,?)";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, anggota.getNim());
            ps.setString(2, anggota.getNama());
            ps.setString(3, anggota.getAlamat());
            ps.setString(4, anggota.getNoHp());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean update(Anggota anggota) {

        String sql = "UPDATE anggota SET nim=?, nama=?, alamat=?, no_hp=? WHERE id_anggota=?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, anggota.getNim());
            ps.setString(2, anggota.getNama());
            ps.setString(3, anggota.getAlamat());
            ps.setString(4, anggota.getNoHp());
            ps.setInt(5, anggota.getIdAnggota());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean delete(int id) {

        String sql = "DELETE FROM anggota WHERE id_anggota=?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<Anggota> getAll() {

        List<Anggota> list = new ArrayList<>();

        String sql = "SELECT * FROM anggota ORDER BY id_anggota ASC";

        try {

            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Anggota anggota = new Anggota();

                anggota.setIdAnggota(rs.getInt("id_anggota"));
                anggota.setNim(rs.getString("nim"));
                anggota.setNama(rs.getString("nama"));
                anggota.setAlamat(rs.getString("alamat"));
                anggota.setNoHp(rs.getString("no_hp"));

                list.add(anggota);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<Anggota> search(String keyword) {

        List<Anggota> list = new ArrayList<>();

        String sql = "SELECT * FROM anggota WHERE nim LIKE ? OR nama LIKE ?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Anggota anggota = new Anggota();

                anggota.setIdAnggota(rs.getInt("id_anggota"));
                anggota.setNim(rs.getString("nim"));
                anggota.setNama(rs.getString("nama"));
                anggota.setAlamat(rs.getString("alamat"));
                anggota.setNoHp(rs.getString("no_hp"));

                list.add(anggota);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public Anggota getById(int id) {

        String sql = "SELECT * FROM anggota WHERE id_anggota=?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Anggota anggota = new Anggota();

                anggota.setIdAnggota(rs.getInt("id_anggota"));
                anggota.setNim(rs.getString("nim"));
                anggota.setNama(rs.getString("nama"));
                anggota.setAlamat(rs.getString("alamat"));
                anggota.setNoHp(rs.getString("no_hp"));

                return anggota;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
    
    public List<Anggota> getPerPage(int limit, int offset) {

    List<Anggota> list = new ArrayList<>();

    String sql = "SELECT * FROM anggota ORDER BY id_anggota ASC LIMIT ? OFFSET ?";

    try {

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, limit);
        ps.setInt(2, offset);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Anggota anggota = new Anggota();

            anggota.setIdAnggota(rs.getInt("id_anggota"));
            anggota.setNim(rs.getString("nim"));
            anggota.setNama(rs.getString("nama"));
            anggota.setAlamat(rs.getString("alamat"));
            anggota.setNoHp(rs.getString("no_hp"));

            list.add(anggota);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return list;
    }
    public int getTotalData() {

        String sql = "SELECT COUNT(*) FROM anggota";

        try {

            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery(sql);

            if(rs.next()){
                return rs.getInt(1);
            }

        } catch(SQLException e){
            e.printStackTrace();
        }

        return 0;
    }
}