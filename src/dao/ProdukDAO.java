/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package dao;

import config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Produk;

/**
 *
 * @author kim
 */
public class ProdukDAO {
    public void insert(Produk p) throws Exception {
        String sql = "INSERT INTO produk(nama, stok, harga) VALUES(?,?,?)";
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, p.getNama());
        ps.setInt(2, p.getStok());
        ps.setDouble(3, p.getHarga());
        ps.executeUpdate();
        conn.close();
    }

    public List<Produk> getAll() throws Exception {
        List<Produk> list = new ArrayList<>();
        String sql = "SELECT * FROM produk";
        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while(rs.next()){
            // nama field dari mysql db
            Produk p = new Produk(
                rs.getInt("id"),
                rs.getString("nama"),
                rs.getInt("stok"),
                rs.getDouble("harga"),
                rs.getInt("supplier_id")
            );
            list.add(p);
        }
        conn.close();
        return list;
    }

    public void delete(int id) throws Exception {
        String sql = "DELETE FROM produk WHERE id=?";
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        conn.close();
    }
    
    // pertemuan 4
    public boolean isStokMinimum(int produkId) throws Exception {
        String sql = "SELECT stok FROM produk WHERE id=?";
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, produkId);
        ResultSet rs = ps.executeQuery();

        boolean stokDibawahLima = false;

        if(rs.next()){
            int stok = rs.getInt("stok");
            if(stok < 5){
                stokDibawahLima = true;
            }
        }

        conn.close();
        return stokDibawahLima;
    }
}
