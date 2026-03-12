package com.comu.oop.view;

import com.comu.oop.dao.UserDAO;
import com.comu.oop.model.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;

public class UserFrame extends JFrame {
    private UserDAO dao = new UserDAO();
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtFirstName, txtLastName, txtEmail, txtId;

    public UserFrame() {
        setTitle("ÇOMÜ OOP - Hızlı Yönetim Paneli");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- SOL PANEL: FORM (EKLE/GÜNCELLE) ---
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 5, 15));
        formPanel.setBorder(BorderFactory.createTitledBorder("Kullanıcı Bilgileri"));
        formPanel.setPreferredSize(new Dimension(300, 0));

        formPanel.add(new JLabel(" ID (Sadece Güncelleme):"));
        txtId = new JTextField(); txtId.setEditable(false); formPanel.add(txtId);

        formPanel.add(new JLabel(" Ad:"));
        txtFirstName = new JTextField(); formPanel.add(txtFirstName);

        formPanel.add(new JLabel(" Soyad:"));
        txtLastName = new JTextField(); formPanel.add(txtLastName);

        formPanel.add(new JLabel(" Email:"));
        txtEmail = new JTextField(); formPanel.add(txtEmail);

        JButton btnAdd = new JButton("Kaydet (Ekle)");
        JButton btnUpdate = new JButton("Güncelle");
        formPanel.add(btnAdd);
        formPanel.add(btnUpdate);

        add(formPanel, BorderLayout.WEST);

        // --- SAĞ PANEL: TABLO ---
        tableModel = new DefaultTableModel(new String[]{"ID", "Ad", "Soyad", "Email"}, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // --- ALT PANEL: SİL VE YENİLE ---
        JPanel bottomPanel = new JPanel();
        JButton btnDelete = new JButton("Seçiliyi Sil");
        JButton btnClear = new JButton("Formu Temizle");
        bottomPanel.add(btnDelete);
        bottomPanel.add(btnClear);
        add(bottomPanel, BorderLayout.SOUTH);

        // --- BUTON AKSİYONLARI ---

        // Tabloya tıklandığında form dolsun
        table.getSelectionModel().addListSelectionListener(e -> {
            if (table.getSelectedRow() != -1) {
                int row = table.getSelectedRow();
                txtId.setText(tableModel.getValueAt(row, 0).toString());
                txtFirstName.setText(tableModel.getValueAt(row, 1).toString());
                txtLastName.setText(tableModel.getValueAt(row, 2).toString());
                txtEmail.setText(tableModel.getValueAt(row, 3).toString());
            }
        });

        // Ekleme
        btnAdd.addActionListener(e -> {
            try {
                dao.addUser(new User(txtFirstName.getText(), txtLastName.getText(), txtEmail.getText()));
                refreshData();
                clearForm();
            } catch (SQLException ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
        });

        // Güncelleme
        btnUpdate.addActionListener(e -> {
            try {
                User u = new User(txtFirstName.getText(), txtLastName.getText(), txtEmail.getText());
                u.setId(Integer.parseInt(txtId.getText()));
                dao.updateUser(u);
                refreshData();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Hata: Önce tablodan birini seçin!"); }
        });

        // Silme
        btnDelete.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                dao.deleteUserById(id);
                refreshData();
                clearForm();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Hata: Silinecek kullanıcıyı seçin!"); }
        });

        btnClear.addActionListener(e -> clearForm());

        refreshData();
    }

    private void refreshData() {
        try {
            tableModel.setRowCount(0);
            for (User u : dao.getAllUsers()) {
                tableModel.addRow(new Object[]{u.getId(), u.getFirstName(), u.getLastName(), u.getEmail()});
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private void clearForm() {
        txtId.setText(""); txtFirstName.setText(""); txtLastName.setText(""); txtEmail.setText("");
        table.clearSelection();
    }
}