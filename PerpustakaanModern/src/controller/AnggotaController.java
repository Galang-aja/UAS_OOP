/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.AnggotaDAO;
import model.Anggota;

import java.util.List;

public class AnggotaController {

    private AnggotaDAO dao;

    public AnggotaController() {
        dao = new AnggotaDAO();
    }

    public boolean tambahAnggota(Anggota anggota) {
        return dao.insert(anggota);
    }

    public boolean ubahAnggota(Anggota anggota) {
        return dao.update(anggota);
    }

    public boolean hapusAnggota(int id) {
        return dao.delete(id);
    }

    public List<Anggota> getAllAnggota() {
        return dao.getAll();
    }

    public List<Anggota> cariAnggota(String keyword) {
        return dao.search(keyword);
    }

    public Anggota getById(int id) {
        return dao.getById(id);
    }
    
    public List<Anggota> getPerPage(int limit, int offset) {
        return dao.getPerPage(limit, offset);
    }
    
    public int getTotalData(){
        return dao.getTotalData();
    }

}