package com.comu.oop;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;
import com.comu.oop.dao.UserDAO;
import com.comu.oop.model.User;
import com.comu.oop.view.UserFrame;

public class Main {

    public static void main(String[] args) {
        UserDAO dao = new UserDAO();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("--- ÇOMÜ OOP Kullanıcı Yönetim Sistemi ---");

        while (running) {
            System.out.println("\n1- Kullanıcı Listele");
            System.out.println("2- Kullanıcı Ekle");
            System.out.println("3- Kullanıcı Güncelle");
            System.out.println("4- Kullanıcı Sil");
            System.out.println("5- Görsel Arayüzü(Swing) Başlat");
            System.out.println("0- Çıkış");
            System.out.print("Seçiminiz: ");

            int secim = scanner.nextInt();
            scanner.nextLine(); // Buffer temizleme

            try {
                switch (secim) {
                    case 1:
                        System.out.println("\n--- Mevcut Kullanıcılar ---");
                        List<User> users = dao.getAllUsers();
                        users.forEach(u -> System.out.println(u.getId() + " | " + u.getFirstName() + " " + u.getLastName() + " | " + u.getEmail()));
                        break;

                    case 2:
                        System.out.print("Ad: ");
                        String name = scanner.nextLine();
                        System.out.print("Soyad: ");
                        String surname = scanner.nextLine();
                        System.out.print("Email: ");
                        String email = scanner.nextLine();
                        
                        dao.addUser(new User(name, surname, email));
                        break;

                    case 3:
                    System.out.print("Güncellenecek Kullanıcı ID: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine(); 
                    User uToUpdate = dao.getUserById(updateId);

                    if (uToUpdate != null) {
                        System.out.print("Yeni Ad (" + uToUpdate.getFirstName() + "): ");
                        String newName = scanner.nextLine();
                        if (!newName.isEmpty()) {
                            uToUpdate.setFirstName(newName);
                        }

                        System.out.print("Yeni Soyad (" + uToUpdate.getLastName() + "): ");
                        String newLastName = scanner.nextLine();
                        if (!newLastName.isEmpty()) {
                            uToUpdate.setLastName(newLastName);
                        }

                        System.out.print("Yeni Email (" + uToUpdate.getEmail() + "): ");
                        String newEmail = scanner.nextLine();
                        if (!newEmail.isEmpty()) {
                            uToUpdate.setEmail(newEmail);
                        }

                        dao.updateUser(uToUpdate);
                        System.out.println("Kullanıcı başarıyla güncellendi.");
                    } else {
                        System.out.println("Kullanıcı bulunamadı.");
                    }
                    break;

                    case 4:
                        System.out.print("Silinecek Kullanıcı ID: ");
                        int deleteId = scanner.nextInt();
                        dao.deleteUserById(deleteId);
                        break;

                    case 5:
                        System.out.println("Görsel arayüz başlatılıyor...");
                        javax.swing.SwingUtilities.invokeLater(() -> {
                            UserFrame frame = new UserFrame();
                            frame.setVisible(true);
                        });
                        break;

                    case 0:
                        running = false;
                        System.out.println("Programdan çıkılıyor...");
                        break;

                    default:
                        System.out.println("Geçersiz seçim!");
                }
            } catch (SQLException e) {
                System.err.println("Veritabanı hatası: " + e.getMessage());
            }
        }
        scanner.close();
    }
}