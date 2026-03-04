/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package dao;

import config.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.TransaksiMasuk;

/**
 *
 * @author kim
 */
public class TransaksiMasukDAO {
    public void insertWithUpdateStock(TransaksiMasuk t) throws Exception {

        Connection conn = DBConnection.getConnection();

        try {
            conn.setAutoCommit(false);

            // 1. Insert transaksi
            String sql1 = "INSERT INTO transaksi_masuk (produk_id, tanggal, jumlah) VALUES (?,?,?)";
            PreparedStatement ps1 = conn.prepareStatement(sql1);
            ps1.setInt(1, t.getProdukId());
            ps1.setDate(2, new java.sql.Date(t.getTanggal().getTime()));
            ps1.setInt(3, t.getJumlah());
            ps1.executeUpdate();

            // 2. Update stok
            String sql2 = "UPDATE produk SET stok = stok + ? WHERE id=?";
            PreparedStatement ps2 = conn.prepareStatement(sql2);
            ps2.setInt(1, t.getJumlah());
            ps2.setInt(2, t.getProdukId());
            ps2.executeUpdate();

            conn.commit();
            System.out.println("Sukses");

        } catch(Exception e) {
            conn.rollback();
            throw e;
        } finally {
            conn.setAutoCommit(true);
            conn.close();
        }
    }
    
    public List<TransaksiMasuk> getAll() throws Exception {
        List<TransaksiMasuk> list = new ArrayList<>();
        String sql = "SELECT * FROM transaksi_masuk";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                TransaksiMasuk t = new TransaksiMasuk();
                t.setId(rs.getInt("id"));
                t.setProdukId(rs.getInt("produk_id"));
                t.setTanggal(rs.getDate("tanggal"));
                t.setJumlah(rs.getInt("jumlah"));
                list.add(t);
            }
        }
        return list;
    }
}