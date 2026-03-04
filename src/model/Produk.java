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
public class Produk {
    private int id;
    private String nama;
    private int stok;
    private double harga;
    private int supplierId;
    
    public Produk(int id, String nama, int stok, double harga, int supplierId) {
        this.id = id;
        this.nama = nama;
        this.stok = stok;
        this.harga = harga;
        this.supplierId = supplierId;
    }

    public Produk() {
    }
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = stok; }

    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }

    public int getSupplierId() { return supplierId; }
    public void setSupplierId(int supplierId) { this.supplierId = supplierId; }
    
    @Override
    public String toString() {
        return nama;
    }
}