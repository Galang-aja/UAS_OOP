/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DBConnection;
import model.Pengembalian;
import model.Peminjaman;
import model.Anggota;
import model.Buku;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.sql.SQLException;


public class PengembalianDAO {

    private Connection conn;

    public PengembalianDAO() {

    try {
        conn = DBConnection.getConnection();
    } catch (SQLException e) {
        e.printStackTrace();
    }

}
    // INSERT
    public boolean insert(Pengembalian pengembalian) {

        String sql = "INSERT INTO pengembalian(id_peminjaman, tanggal_pengembalian, terlambat, denda) VALUES(?,?,?,?)";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, pengembalian.getIdPeminjaman());
            ps.setDate(2, pengembalian.getTanggalPengembalian());
            ps.setInt(3, pengembalian.getTerlambat());
            ps.setDouble(4, pengembalian.getDenda());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // UPDATE
    public boolean update(Pengembalian pengembalian) {

        String sql = "UPDATE pengembalian SET id_peminjaman=?, tanggal_pengembalian=?, terlambat=?, denda=? WHERE id_pengembalian=?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, pengembalian.getIdPeminjaman());
            ps.setDate(2, pengembalian.getTanggalPengembalian());
            ps.setInt(3, pengembalian.getTerlambat());
            ps.setDouble(4, pengembalian.getDenda());
            ps.setInt(5, pengembalian.getIdPengembalian());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // DELETE
    public boolean delete(int id) {

        String sql = "DELETE FROM pengembalian WHERE id_pengembalian=?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // GET ALL
    public List<Pengembalian> getAll() {

        List<Pengembalian> list = new ArrayList<>();

        String sql = "SELECT * FROM pengembalian ORDER BY id_pengembalian ASC";

        try {

            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Pengembalian pengembalian = new Pengembalian();

                pengembalian.setIdPengembalian(rs.getInt("id_pengembalian"));
                pengembalian.setIdPeminjaman(rs.getInt("id_peminjaman"));
                pengembalian.setTanggalPengembalian(rs.getDate("tanggal_pengembalian"));
                pengembalian.setTerlambat(rs.getInt("terlambat"));
                pengembalian.setDenda(rs.getDouble("denda"));

                list.add(pengembalian);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // SEARCH
    public List<Pengembalian> search(String keyword) {

        List<Pengembalian> list = new ArrayList<>();

        String sql = "SELECT * FROM pengembalian\n" +
        "WHERE id_peminjaman=?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Pengembalian pengembalian = new Pengembalian();

                pengembalian.setIdPengembalian(rs.getInt("id_pengembalian"));
                pengembalian.setIdPeminjaman(rs.getInt("id_peminjaman"));
                pengembalian.setTanggalPengembalian(rs.getDate("tanggal_pengembalian"));
                pengembalian.setTerlambat(rs.getInt("terlambat"));
                pengembalian.setDenda(rs.getDouble("denda"));

                list.add(pengembalian);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // GET BY ID
    public Pengembalian getById(int id) {

        String sql = "SELECT * FROM pengembalian WHERE id_pengembalian=?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Pengembalian pengembalian = new Pengembalian();

                pengembalian.setIdPengembalian(rs.getInt("id_pengembalian"));
                pengembalian.setIdPeminjaman(rs.getInt("id_peminjaman"));
                pengembalian.setTanggalPengembalian(rs.getDate("tanggal_pengembalian"));
                pengembalian.setTerlambat(rs.getInt("terlambat"));
                pengembalian.setDenda(rs.getDouble("denda"));

                return pengembalian;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
    
    public boolean tambahStok(int idBuku){

    String sql =
        "UPDATE buku SET stok = stok + 1 WHERE id_buku=?";

    try{

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1,idBuku);

        return ps.executeUpdate()>0;

    }catch(SQLException e){

        e.printStackTrace();

    }

    return false;
}
    
    public boolean updateStatus(int idPeminjaman){
        
        String sql = "UPDATE peminjaman "
           + "SET status='Dikembalikan' "
           + "WHERE id_peminjaman=?";
    
         try {

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, idPeminjaman);

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
    }
    
    public Peminjaman cariPeminjaman(int idPeminjaman){

        String sql = "SELECT * FROM peminjaman WHERE id_peminjaman=?";

        try{

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idPeminjaman);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                Peminjaman p = new Peminjaman();

                p.setIdPeminjaman(rs.getInt("id_peminjaman"));
                p.setIdAnggota(rs.getInt("id_anggota"));
                p.setIdBuku(rs.getInt("id_buku"));
                p.setIdUser(rs.getInt("id_user"));
                p.setTanggalPinjam(rs.getDate("tanggal_pinjam"));
                p.setTanggalKembali(rs.getDate("tanggal_kembali"));
                p.setStatus(rs.getString("status"));

                return p;
            }

        }catch(SQLException e){
        e.printStackTrace();
        }

        return null;
    }
    
    public Anggota cariAnggotaById(int id){

        String sql = "SELECT * FROM anggota WHERE id_anggota=?";

        try{

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                Anggota a = new Anggota();

                a.setIdAnggota(rs.getInt("id_anggota"));
                a.setNama(rs.getString("nama"));

                return a;
            }

        }catch(SQLException e){
            e.printStackTrace();
        }

        return null;
    }
    
    public Buku cariBukuById(int id){

        String sql = "SELECT * FROM buku WHERE id_buku=?";

        try{

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1,id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                Buku b = new Buku();

                b.setIdBuku(rs.getInt("id_buku"));
                b.setJudul(rs.getString("judul"));

                return b;
            }

        }catch(SQLException e){
            e.printStackTrace();
        }

        return null;
    }
    
    public boolean sudahDikembalikan(int idPeminjaman){

        String sql =
            "SELECT COUNT(*) FROM pengembalian WHERE id_peminjaman=?";

        try{

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1,idPeminjaman);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                return rs.getInt(1)>0;
            }

        }catch(SQLException e){
            e.printStackTrace();
        }

        return false;
    }
    
    public boolean updateStatusPeminjaman(int idPeminjaman){

        String sql = "UPDATE peminjaman SET status='Dikembalikan' WHERE id_peminjaman=?";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idPeminjaman);

            int hasil = ps.executeUpdate();

            return hasil > 0;

        } catch(Exception e){
            System.out.println(e.getMessage());
            return false;
        }
    }

}
