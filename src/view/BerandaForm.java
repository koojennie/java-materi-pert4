/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package view;

/**
 *
 * @author kim
 */
import javax.swing.*;
import view.TransaksiMasukForm;

public class BerandaForm extends JFrame {

    JButton btnProduk = new JButton("Manajemen Produk");
    JButton btnTransaksiMasuk = new JButton("Transaksi Masuk");
    JButton btnTransaksiKeluar = new JButton("Transaksi Keluar");

    public BerandaForm() {
        setTitle("Sistem Inventori - Beranda");
        setSize(400,250);
        setLayout(null);

        btnProduk.setBounds(100,60,200,40);
        btnTransaksiMasuk.setBounds(100,120,200,40);
        btnTransaksiKeluar.setBounds(100,180,200,40);

        add(btnProduk);
        add(btnTransaksiMasuk);
        add(btnTransaksiKeluar);

        // Event tombol Produk
        btnProduk.addActionListener(e -> {
            new ProdukForm();
            dispose();
        });

        // Event tombol Transaksi Masuk
        btnTransaksiMasuk.addActionListener(e -> {
            new TransaksiMasukForm();
            dispose();
        });
        
        // Event tombol Transaksi Keluar
        btnTransaksiKeluar.addActionListener(e -> {
            new TransaksiKeluarForm();
            dispose();
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // posisi tengah
        setVisible(true);
    }
}
