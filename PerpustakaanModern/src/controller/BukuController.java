/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.BukuDAO;
import model.Buku;

import java.util.List;

/**
 *
 * @author Dicky
 */
public class BukuController {
    
    private BukuDAO bukuDAO;

    public BukuController() {
        bukuDAO = new BukuDAO();
    }

    // Menyimpan data buku
    public boolean tambahBuku(Buku buku) {
        return bukuDAO.tambahBuku(buku);
    }

    // Mengambil semua data buku
    
    public List<Buku> getBukus() {
        return bukuDAO.getBukuPerHalaman(0, 0);
    }
    
    public boolean ubahBuku(Buku buku){
        return bukuDAO.ubahBuku(buku);
    }
    
    public boolean hapusBuku(String kodeBuku){
        return bukuDAO.hapusBuku(kodeBuku);
    }
    
    public List<Buku> getBukuPerHalaman(int limit,int offset){
        return bukuDAO.getBukuPerHalaman(limit,offset);
    }
    
    public int getStok(int idBuku){
        return bukuDAO.getStok(idBuku);
    }

    public boolean kurangiStok(int idBuku){
        return bukuDAO.kurangiStok(idBuku);
    }
    
    public boolean tambahStok(int idBuku){
        return bukuDAO.tambahStok(idBuku);
    }
    
    public List<Buku> cariBuku(String keyword){
        return bukuDAO.cariBuku(keyword);

    }
}
