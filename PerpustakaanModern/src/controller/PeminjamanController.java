/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.PeminjamanDAO;
import model.Anggota;
import model.Buku;
import model.Peminjaman;
import java.util.List;



/**
 *
 * @author Dicky
 */

public class PeminjamanController {

    private PeminjamanDAO peminjamanDAO;
    
    

    public PeminjamanController() {
        peminjamanDAO = new PeminjamanDAO();
    }

   public Anggota cariAnggotaById(int id){
        return peminjamanDAO.cariAnggotaById(id);
    }

    public Buku cariBukuById(int id){
        return peminjamanDAO.cariBukuById(id);
    }
    
    public boolean tambahPeminjaman(Peminjaman p){
        return peminjamanDAO.tambahPeminjaman(p);
    }
    
    public List<Peminjaman> getAllPeminjaman() {
        return peminjamanDAO.getAllPeminjaman();
    }

    public boolean ubahPeminjaman(Peminjaman p){
        return peminjamanDAO.ubahPeminjaman(p);
    }
    
    public boolean hapusPeminjaman(int id){
        return peminjamanDAO.hapusPeminjaman(id);
    }
    
    public Peminjaman getById(int id){
        return peminjamanDAO.getById(id);
    }
    
    public Peminjaman cariPeminjaman(int id){
        return peminjamanDAO.getById(id);

    }
    
    public Anggota cariAnggota(String nim) {
        return peminjamanDAO.cariAnggota(nim);
    }

    public Buku cariBuku(String kode) {
        return peminjamanDAO.cariBuku(kode);
    }
}



