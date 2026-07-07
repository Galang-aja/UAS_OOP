/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.PengembalianDAO;
import model.Pengembalian;
import model.Anggota;
import model.Peminjaman;
import model.Buku;

import java.util.List;

public class PengembalianController {

    private PengembalianDAO dao;

    public PengembalianController() {
        dao = new PengembalianDAO();
    }

    // Tambah Data
    public boolean tambahPengembalian(Pengembalian pengembalian) {
        if (dao.insert(pengembalian)) {

            Peminjaman pinjam =
                    dao.cariPeminjaman(pengembalian.getIdPeminjaman());

            if (pinjam != null) {

                dao.tambahStok(pinjam.getIdBuku());
                
                System.out.println(
                    "ID peminjaman yang diupdate : "
                    + pengembalian.getIdPeminjaman()
                );


                boolean status = dao.updateStatus(
                        pengembalian.getIdPeminjaman()
                );


                System.out.println(
                    "Hasil update status : " + status
                );


                return status;
            }

            return true;
        }

        return false;
    }

    public boolean ubahPengembalian(Pengembalian pengembalian) {
        return dao.update(pengembalian);
    }

    public boolean hapusPengembalian(int id) {
        return dao.delete(id);
    }

    public List<Pengembalian> getAllPengembalian() {
        return dao.getAll();
    }

    public List<Pengembalian> cariPengembalian(String keyword) {
        return dao.search(keyword);
    }

    public Pengembalian getById(int id) {
        return dao.getById(id);
    }
    
    public Peminjaman cariPeminjaman(int id){
        return dao.cariPeminjaman(id);
    }

    public Anggota cariAnggotaById(int id){
        return dao.cariAnggotaById(id);
    }

    public Buku cariBukuById(int id){
        return dao.cariBukuById(id);
    }
    
    public boolean sudahDikembalikan(int id){
        return dao.sudahDikembalikan(id);
    }
    

}

