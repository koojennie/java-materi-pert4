/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package dao;

import model.Supplier;
import config.DBConnection;
import java.sql.*;
import java.util.*;

/**
 *
 * @author kim
 */
public class SupplierDAO {
    public void insert(Supplier s) throws Exception {
        String sql = "INSERT INTO supplier(nama_supplier, alamat) VALUES (?,?)";
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, s.getNamaSupplier());
        ps.setString(2, s.getAlamat());
        ps.executeUpdate();
        conn.close();
    }

    public List<Supplier> getAll() throws Exception {
        List<Supplier> list = new ArrayList<>();
        String sql = "SELECT * FROM supplier";
        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while(rs.next()){
            Supplier s = new Supplier(
                rs.getInt("id"),
                rs.getString("nama_supplier"),
                rs.getString("alamat")
            );
            list.add(s);
        }
        conn.close();
        return list;
    }
    
    public List<String> getProdukWithSupplier() throws Exception {
        List<String> list = new ArrayList<>();
        String sql = "SELECT p.nama, s.nama_supplier "
                   + "FROM produk p "
                   + "JOIN supplier s ON p.supplier_id = s.id";

        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while(rs.next()){
            String data = rs.getString("nama") + 
                          " - " + 
                          rs.getString("nama_supplier");
            list.add(data);
        }
        conn.close();
        return list;
    }
}
