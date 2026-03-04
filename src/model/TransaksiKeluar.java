/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package model;

/**
 *
 * @author kim
 */
import java.util.Date;

public class TransaksiKeluar {
    private int id;
    private int produkId;
    private Date tanggal;
    private int jumlah;

    public TransaksiKeluar() {}

    public TransaksiKeluar(int id, int produkId, Date tanggal, int jumlah) {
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
}
