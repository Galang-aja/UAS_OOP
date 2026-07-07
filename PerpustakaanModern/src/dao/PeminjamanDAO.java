/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DBConnection;
import model.Peminjaman;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Anggota;
import model.Buku;

/**
 *
 * @author Dicky
 */
public class PeminjamanDAO {
    
     private Connection conn;

    public PeminjamanDAO() {

        try {

            conn = DBConnection.getConnection();

        } catch (SQLException e) {

            e.printStackTrace();

        }
    }
    
    public boolean tambahPeminjaman(Peminjaman p) {

    try {

        // 1. Cek stok
        String cekStok = "SELECT stok FROM buku WHERE id_buku = ?";

        PreparedStatement psCek = conn.prepareStatement(cekStok);
        psCek.setInt(1, p.getIdBuku());

        ResultSet rs = psCek.executeQuery();

        if (rs.next()) {

            int stok = rs.getInt("stok");

            if (stok <= 0) {
                return false;
            }

        } else {
            return false;
        }

        // 2. Simpan peminjaman
        String sql = "INSERT INTO peminjaman "
                + "(id_anggota,id_buku,id_user,tanggal_pinjam,tanggal_kembali,status)"
                + " VALUES(?,?,?,?,?,?)";

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, p.getIdAnggota());
        ps.setInt(2, p.getIdBuku());
        ps.setInt(3, p.getIdUser());

        ps.setDate(4, p.getTanggalPinjam());
        ps.setDate(5, p.getTanggalKembali());

        ps.setString(6, p.getStatus());

        int hasil = ps.executeUpdate();

        if (hasil > 0) {

            // 3. Kurangi stok
            String update = "UPDATE buku SET stok = stok - 1 WHERE id_buku = ?";

            PreparedStatement psUpdate = conn.prepareStatement(update);

            psUpdate.setInt(1, p.getIdBuku());

            psUpdate.executeUpdate();

            return true;

        }

    } catch (SQLException e) {

        e.printStackTrace();

    }

    return false;

}
    public boolean ubahPeminjaman(Peminjaman p){

    String sql = "UPDATE peminjaman SET "
            + "id_anggota=?,"
            + "id_buku=?,"
            + "id_user=?,"
            + "tanggal_pinjam=?,"
            + "tanggal_kembali=?,"
            + "status=? "
            + "WHERE id_peminjaman=?";

    try{

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, p.getIdAnggota());
        ps.setInt(2, p.getIdBuku());
        ps.setInt(3, p.getIdUser());
        ps.setDate(4, p.getTanggalPinjam());
        ps.setDate(5, p.getTanggalKembali());
        ps.setString(6, p.getStatus());
        ps.setInt(7, p.getIdPeminjaman());

        return ps.executeUpdate()>0;

    }catch(SQLException e){

        e.printStackTrace();

    }

    return false;

}
   

    public boolean hapusPeminjaman(int idPeminjaman){

    try{

        // Ambil id_buku dari transaksi
        String sqlCari = "SELECT id_buku FROM peminjaman WHERE id_peminjaman=?";

        PreparedStatement psCari = conn.prepareStatement(sqlCari);

        psCari.setInt(1, idPeminjaman);

        ResultSet rs = psCari.executeQuery();

        if(rs.next()){

            int idBuku = rs.getInt("id_buku");

            // Tambah stok buku
            String sqlStok = "UPDATE buku SET stok = stok + 1 WHERE id_buku=?";

            PreparedStatement psStok = conn.prepareStatement(sqlStok);

            psStok.setInt(1, idBuku);

            psStok.executeUpdate();

            // Hapus transaksi
            String sqlDelete = "DELETE FROM peminjaman WHERE id_peminjaman=?";

            PreparedStatement psDelete = conn.prepareStatement(sqlDelete);

            psDelete.setInt(1, idPeminjaman);

            return psDelete.executeUpdate() > 0;

        }

    }catch(SQLException e){

        e.printStackTrace();

    }

    return false;
}
    
    public Anggota cariAnggotaById(int idAnggota){

    String sql = "SELECT * FROM anggota WHERE id_anggota=?";

    try{

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, idAnggota);

        ResultSet rs = ps.executeQuery();

        if(rs.next()){

            Anggota a = new Anggota();

            a.setIdAnggota(rs.getInt("id_anggota"));
            a.setNim(rs.getString("nim"));
            a.setNama(rs.getString("nama"));
            a.setAlamat(rs.getString("alamat"));
            a.setNoHp(rs.getString("no_hp"));

            return a;
        }

    }catch(SQLException e){
        e.printStackTrace();
    }

    return null;
}
    
    public Anggota cariAnggota(String nim) {

    String sql = "SELECT * FROM anggota WHERE nim = ?";

    try {

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, nim);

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
    
    
    public Buku cariBukuById(int idBuku){

    String sql = "SELECT * FROM buku WHERE id_buku=?";

    try{

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, idBuku);

        ResultSet rs = ps.executeQuery();

        if(rs.next()){

            Buku b = new Buku();

            b.setIdBuku(rs.getInt("id_buku"));
            b.setKodeBuku(rs.getString("kode_buku"));
            b.setJudul(rs.getString("judul"));
            b.setStok(rs.getInt("stok"));

            return b;
        }

    }catch(SQLException e){
        e.printStackTrace();
    }

    return null;
}
    
    public List<Peminjaman> getAllPeminjaman(){

    List<Peminjaman> list = new ArrayList<>();

    String sql = "SELECT * FROM peminjaman";

    try{

        PreparedStatement ps = conn.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while(rs.next()){

            Peminjaman p = new Peminjaman();

            p.setIdPeminjaman(rs.getInt("id_peminjaman"));
            p.setIdAnggota(rs.getInt("id_anggota"));
            p.setIdBuku(rs.getInt("id_buku"));
            p.setIdUser(rs.getInt("id_user"));
            p.setTanggalPinjam(rs.getDate("tanggal_pinjam"));
            p.setTanggalKembali(rs.getDate("tanggal_kembali"));
            p.setStatus(rs.getString("status"));

            list.add(p);

        }

    }catch(SQLException e){

        e.printStackTrace();

    }

    return list;

}
    
    public Buku cariBuku(String kode) {

    String sql = "SELECT * FROM buku WHERE kode_buku = ?";

    try {

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, kode);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            Buku buku = new Buku();

            buku.setIdBuku(rs.getInt("id_buku"));
            buku.setKodeBuku(rs.getString("kode_buku"));
            buku.setJudul(rs.getString("judul"));
            buku.setPenulis(rs.getString("penulis"));
            buku.setPenerbit(rs.getString("penerbit"));
            buku.setTahun(rs.getInt("tahun"));
            buku.setStok(rs.getInt("stok"));

            return buku;
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}
    
    
  public Peminjaman getById(int idPeminjaman) {

    String sql = "SELECT * FROM peminjaman WHERE id_peminjaman=?";

    try {

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, idPeminjaman);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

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

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}
  
  
    
   
}
