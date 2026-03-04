/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package model;

import java.sql.Date;

/**
 *
 * @author kim
 */
public class TransaksiMasuk {
    private int id;
    private int produkId;
    private Date tanggal;
    private int jumlah;

    public TransaksiMasuk() {}

    public TransaksiMasuk(int id, int produkId, Date tanggal, int jumlah) {
        this.id = id;
        this.produkId = produkId;
        this.tanggal = tanggal;
        this.jumlah = jumlah;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getProdukId() { return produkId; }
    public void setProdukId(int produkId) { this.produkId = produkId; }

    public Date getTanggal() { return tanggal; }
    public void setTanggal(Date tanggal) { this.tanggal = tanggal; }

    public int getJumlah() { return jumlah; }
    public void setJumlah(int jumlah) { this.jumlah = jumlah; }
    
    @Override 
    public String toString() {
        return "TransaksiMasuk [id=" + id + ", produkId=" + produkId + ", tanggal=" + tanggal + ", jumlah=" + jumlah + "]";
    }
}
