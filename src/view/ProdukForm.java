/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package view;

import dao.ProdukDAO;
import dao.SupplierDAO;
import javax.swing.*;
import model.Produk;
import model.Supplier;

/**
 *
 * @author kim
 */
public class ProdukForm extends JFrame {
    JTextField txtNama = new JTextField();
    JTextField txtStok = new JTextField();
    JTextField txtHarga = new JTextField();
    JButton btnSimpan = new JButton("Simpan");
    JLabel labelNama = new JLabel("Nama");
    JLabel labelStok = new JLabel("Stok");
    JLabel labelHarga = new JLabel("Harga");
    JComboBox<Supplier> cmbSupplier = new JComboBox<>();
    JLabel labelSupplier = new JLabel("Supplier");

    ProdukDAO dao = new ProdukDAO();

    public ProdukForm() {
        setTitle("Manajemen Produk");
        setSize(400,300);
        setLayout(null);

        txtNama.setBounds(100,30,200,25);
        txtStok.setBounds(100,70,200,25);
        txtHarga.setBounds(100,110,200,25);
        btnSimpan.setBounds(100,190,100,30);
        labelNama.setBounds(30,30,60,25);
        labelStok.setBounds(30,70,60,25);
        labelHarga.setBounds(30,110,60,25);
        cmbSupplier.setBounds(100,150,200,25);
        labelSupplier.setBounds(30,150,60,25);

        add(txtNama);
        add(txtStok);
        add(txtHarga);
        add(btnSimpan);
        add(labelNama);
        add(labelStok);
        add(labelHarga);
        add(cmbSupplier);
        add(labelSupplier);
        loadSupplier();

        btnSimpan.addActionListener(e -> simpan());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void simpan() {
        try {
            Produk p = new Produk();
            p.setNama(txtNama.getText());
            p.setStok(Integer.parseInt(txtStok.getText()));
            p.setHarga(Double.parseDouble(txtHarga.getText()));

            // mengambil supplier dari combobox
            Supplier s = (Supplier) cmbSupplier.getSelectedItem();
            p.setSupplierId(s.getId());
        
            dao.insert(p);
            JOptionPane.showMessageDialog(this,"Data berhasil disimpan");
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage());
        }
    }
    
    private void loadSupplier() {
        try {
            SupplierDAO dao = new SupplierDAO();
            for(Supplier s : dao.getAll()){
                cmbSupplier.addItem(s);
            }
        } catch(Exception e){
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}
