/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package dao;

/**
 *
 * @author kim
 */
import config.DBConnection;
import model.TransaksiKeluar;
import java.sql.*;

public class TransaksiKeluarDAO {

    public void insertWithUpdateStock(TransaksiKeluar t) throws Exception {

        Connection conn = DBConnection.getConnection();

        try {
            conn.setAutoCommit(false);

            // 1. Cek stok saat ini
            String cekSql = "SELECT stok FROM produk WHERE id=?";
            PreparedStatement cekPs = conn.prepareStatement(cekSql);
            cekPs.setInt(1, t.getProdukId());
            ResultSet rs = cekPs.executeQuery();

            if(!rs.next()){
                throw new Exception("Produk tidak ditemukan");
            }

            int stokSekarang = rs.getInt("stok");

            if(t.getJumlah() > stokSekarang){
                throw new Exception("Stok tidak mencukupi!");
            }

            // 2. Insert transaksi
            String sql1 = "INSERT INTO transaksi_keluar(produk_id,tanggal,jumlah) VALUES(?,?,?)";
            PreparedStatement ps1 = conn.prepareStatement(sql1);
            ps1.setInt(1, t.getProdukId());
            ps1.setDate(2, new java.sql.Date(t.getTanggal().getTime()));
            ps1.setInt(3, t.getJumlah());
            ps1.executeUpdate();

            // 3. Update stok (dikurangi)
            String sql2 = "UPDATE produk SET stok = stok - ? WHERE id=?";
            PreparedStatement ps2 = conn.prepareStatement(sql2);
            ps2.setInt(1, t.getJumlah());
            ps2.setInt(2, t.getProdukId());
            ps2.executeUpdate();

            conn.commit();

        } catch(Exception e){
            conn.rollback();
            throw e;
        } finally {
            conn.setAutoCommit(true);
            conn.close();
        }
    }
    
    
}
