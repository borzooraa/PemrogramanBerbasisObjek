/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package frontend;

import backend.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class FrmBuku extends JFrame {

    private final JTextField txtIdBuku = new JTextField(10);
    private final JComboBox<Kategori> cmbKategori = new JComboBox<>();
    private final JTextField txtJudul = new JTextField(24);
    private final JTextField txtPenerbit = new JTextField(24);
    private final JTextField txtPenulis = new JTextField(24);
    private final JTextField txtCari = new JTextField(18);

    private final JButton btnSimpan = new JButton("Simpan");
    private final JButton btnTambahBaru = new JButton("Tambah Baru");
    private final JButton btnHapus = new JButton("Hapus");
    private final JButton btnCari = new JButton("Cari");

    private final JTable tblBuku = new JTable();

    public FrmBuku() {
        setTitle("Data Buku");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        initUI();
        pack();
        setLocationRelativeTo(null);

        tampilkanCmbKategori();
        tampilkanData();
        kosongkanForm();
    }

    private void initUI() {
        txtIdBuku.setEnabled(false);

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        addRow(formPanel, gbc, 0, "ID Buku", txtIdBuku);
        addRow(formPanel, gbc, 1, "Kategori", cmbKategori);
        addRow(formPanel, gbc, 2, "Judul", txtJudul);
        addRow(formPanel, gbc, 3, "Penerbit", txtPenerbit);
        addRow(formPanel, gbc, 4, "Penulis", txtPenulis);

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        actionPanel.add(btnSimpan);
        actionPanel.add(btnTambahBaru);
        actionPanel.add(btnHapus);
        actionPanel.add(new JLabel("Cari:"));
        actionPanel.add(txtCari);
        actionPanel.add(btnCari);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(actionPanel, BorderLayout.SOUTH);

        JScrollPane scrollPane = new JScrollPane(tblBuku);

        setLayout(new BorderLayout(8, 8));
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        btnSimpan.addActionListener(e -> simpanData());
        btnTambahBaru.addActionListener(e -> {
            kosongkanForm();
            tblBuku.clearSelection();
        });
        btnHapus.addActionListener(e -> hapusData());
        btnCari.addActionListener(e -> tampilkan(new Buku().search(txtCari.getText())));
        txtCari.addActionListener(e -> tampilkan(new Buku().search(txtCari.getText())));

        tblBuku.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                pilihBaris();
            }
        });
    }

    private void addRow(JPanel panel, GridBagConstraints gbc, int row, String label, java.awt.Component comp) {
        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.weightx = 0;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        panel.add(comp, gbc);
    }

    @SuppressWarnings("unchecked")
    public void tampilkanCmbKategori() {
        DefaultComboBoxModel<Kategori> model = new DefaultComboBoxModel<>();
        for (Kategori k : new Kategori().getAll()) {
            model.addElement(k);
        }
        cmbKategori.setModel(model);
    }

    public void kosongkanForm() {
        txtIdBuku.setText("0");
        if (cmbKategori.getItemCount() > 0) {
            cmbKategori.setSelectedIndex(0);
        }
        txtJudul.setText("");
        txtPenerbit.setText("");
        txtPenulis.setText("");
        txtJudul.requestFocus();
    }

    private void tampilkan(ArrayList<Buku> list) {
        String[] kolom = {"ID", "Kategori", "Judul", "Penulis", "Penerbit"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Buku buku : list) {
            model.addRow(new Object[]{
                buku.getIdbuku(),
                buku.getKategori().getNama(),
                buku.getJudul(),
                buku.getPenulis(),
                buku.getPenerbit()
            });
        }
        tblBuku.setModel(model);
    }

    public void tampilkanData() {
        tampilkan(new Buku().getAll());
    }

    private void simpanData() {
        String judul = txtJudul.getText().trim();
        if (judul.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Judul buku wajib diisi.");
            txtJudul.requestFocus();
            return;
        }

        Buku buku = new Buku();
        buku.setIdbuku(Integer.parseInt(txtIdBuku.getText()));
        buku.setKategori((Kategori) cmbKategori.getSelectedItem());
        buku.setJudul(judul);
        buku.setPenerbit(txtPenerbit.getText().trim());
        buku.setPenulis(txtPenulis.getText().trim());
        buku.save();

        txtIdBuku.setText(String.valueOf(buku.getIdbuku()));
        tampilkanData();
    }

    private void hapusData() {
        int row = tblBuku.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data pada tabel terlebih dahulu.");
            return;
        }
        int jawab = JOptionPane.showConfirmDialog(
                this, "Hapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (jawab != JOptionPane.YES_OPTION) {
            return;
        }

        int id = (int) tblBuku.getValueAt(row, 0);
        new Buku().getById(id).delete();
        kosongkanForm();
        tampilkanData();
    }

    private void pilihBaris() {
        int row = tblBuku.getSelectedRow();
        if (row < 0) {
            return;
        }
        int id = (int) tblBuku.getValueAt(row, 0);
        Buku buku = new Buku().getById(id);

        txtIdBuku.setText(String.valueOf(buku.getIdbuku()));
        cmbKategori.setSelectedItem(buku.getKategori());
        txtJudul.setText(buku.getJudul());
        txtPenerbit.setText(buku.getPenerbit());
        txtPenulis.setText(buku.getPenulis());
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new FrmBuku().setVisible(true));
    }
}
