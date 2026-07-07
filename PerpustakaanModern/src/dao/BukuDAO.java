/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DBConnection;
import model.Buku;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Dicky
 */
public class BukuDAO {
    
    private Connection conn;

    public BukuDAO() {
        try {
            conn = DBConnection.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public boolean tambahBuku(Buku buku) {

    String sql = "INSERT INTO buku(id_kategori, kode_buku, judul, penulis, penerbit, tahun, stok) VALUES (?, ?, ?, ?, ?, ?, ?)";

    try {

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, buku.getIdKategori());
        ps.setString(2, buku.getKodeBuku());
        ps.setString(3, buku.getJudul());
        ps.setString(4, buku.getPenulis());
        ps.setString(5, buku.getPenerbit());
        ps.setInt(6, buku.getTahun());
        ps.setInt(7, buku.getStok());

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
}
    
    public List<Buku> getBukuPerHalaman(int limit, int offset) {

    List<Buku> daftarBuku = new ArrayList<>();

    String sql = "SELECT * FROM buku LIMIT ? OFFSET ?";

    try {

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, limit);
        ps.setInt(2, offset);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Buku buku = new Buku();

            buku.setIdBuku(rs.getInt("id_buku"));
            buku.setIdKategori(rs.getInt("id_kategori"));
            buku.setKodeBuku(rs.getString("kode_buku"));
            buku.setJudul(rs.getString("judul"));
            buku.setPenulis(rs.getString("penulis"));
            buku.setPenerbit(rs.getString("penerbit"));
            buku.setTahun(rs.getInt("tahun"));
            buku.setStok(rs.getInt("stok"));

            daftarBuku.add(buku);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return daftarBuku;
}
    
    public boolean ubahBuku(Buku buku) {

    String sql = "UPDATE buku SET id_kategori=?, kode_buku=?, judul=?, penulis=?, penerbit=?, tahun=?, stok=? WHERE kode_buku=?";

    try {

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, buku.getIdKategori());
        ps.setString(2, buku.getKodeBuku());
        ps.setString(3, buku.getJudul());
        ps.setString(4, buku.getPenulis());
        ps.setString(5, buku.getPenerbit());
        ps.setInt(6, buku.getTahun());
        ps.setInt(7, buku.getStok());

        // WHERE kode_buku
        ps.setString(8, buku.getKodeBuku());

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
}
    
    public boolean hapusBuku(String kodeBuku){

    String sql = "DELETE FROM buku WHERE kode_buku=?";

    try{

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, kodeBuku);

        return ps.executeUpdate() > 0;

    }catch(SQLException e){

        e.printStackTrace();

    }

    return false;

}
    
    public boolean kurangiStok(int idBuku){

    String sql = "UPDATE buku SET stok = stok - 1 WHERE id_buku = ? AND stok > 0";

    try{

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, idBuku);

        return ps.executeUpdate() > 0;

    }catch(SQLException e){

        e.printStackTrace();
    }

    return false;
}
    
    public int getStok(int idBuku){

    String sql = "SELECT stok FROM buku WHERE id_buku = ?";

    try{

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, idBuku);

        ResultSet rs = ps.executeQuery();

        if(rs.next()){

            return rs.getInt("stok");

        }

    }catch(SQLException e){

        e.printStackTrace();

    }

    return 0;
}
    
    public boolean tambahStok(int idBuku){

    String sql = "UPDATE buku SET stok = stok + 1 WHERE id_buku = ?";

    try{

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, idBuku);

        return ps.executeUpdate() > 0;

    }catch(SQLException e){

        e.printStackTrace();

    }

    return false;
}
    
    public List<Buku> cariBuku(String keyword){

    List<Buku> daftarBuku = new ArrayList<>();

    String sql = "SELECT * FROM buku WHERE "
            + "kode_buku LIKE ? OR "
            + "judul LIKE ? OR "
            + "penulis LIKE ? OR "
            + "penerbit LIKE ?";

    try{

        PreparedStatement ps = conn.prepareStatement(sql);

        String cari = "%" + keyword + "%";

        ps.setString(1, cari);
        ps.setString(2, cari);
        ps.setString(3, cari);
        ps.setString(4, cari);

        ResultSet rs = ps.executeQuery();

        while(rs.next()){

            Buku buku = new Buku();

            buku.setIdBuku(rs.getInt("id_buku"));
            buku.setIdKategori(rs.getInt("id_kategori"));
            buku.setKodeBuku(rs.getString("kode_buku"));
            buku.setJudul(rs.getString("judul"));
            buku.setPenulis(rs.getString("penulis"));
            buku.setPenerbit(rs.getString("penerbit"));
            buku.setTahun(rs.getInt("tahun"));
            buku.setStok(rs.getInt("stok"));

            daftarBuku.add(buku);
        }

    }catch(SQLException e){
        e.printStackTrace();
    }

    return daftarBuku;
}
}
