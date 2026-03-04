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
public class Supplier {
    private int id;
    private String namaSupplier;
    private String alamat;

    public Supplier() {}

    public Supplier(int id, String namaSupplier, String alamat) {
        this.id = id;
        this.namaSupplier = namaSupplier;
        this.alamat = alamat;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNamaSupplier() { return namaSupplier; }
    public void setNamaSupplier(String namaSupplier) { this.namaSupplier = namaSupplier; }

    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }

    @Override
    public String toString() {
        return namaSupplier; // penting untuk JComboBox
    }
}
