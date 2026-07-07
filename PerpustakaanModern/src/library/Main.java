/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package library;
import config.DBConnection;
import java.sql.Connection;

/**
 *
 * @author Dicky
 */
public class Main {
     
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.getConnection();

            if (conn != null) {
                System.out.println("Koneksi Berhasil ke Database!");
            }

        } catch (Exception e) {
            System.out.println("Koneksi Gagal!");
            e.printStackTrace();
        }

    }

        // TODO code application logic here


}
    

