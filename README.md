Kullanıcı Yönetim Sistemi (Java CRUD)
Bu proje, Java ve MySQL veritabanı kullanılarak geliştirilmiş, Nesneye Yönelik Programlama (OOP) prensiplerini temel alan bir yönetim sistemidir. Uygulama hem bir Konsol (CLI) menüsü üzerinden hem de Görsel Arayüz (Swing GUI) üzerinden yönetilebilmektedir.

Kullanılan Teknolojiler
Dil: Java SE

Veritabanı: MySQL

Bağlantı: JDBC (Java Database Connectivity)

Arayüz: Java Swing & AWT

Mimari: Katmanlı Mimari (Layered Architecture - DAO Pattern)
Proje Yapısı (Klasör Hiyerarşisi)
Kodun sürdürülebilir olması için proje şu paketlere ayrılmıştır:

com.comu.oop.model: Kullanıcı nesnesini temsil eden sınıf (Entity).

com.comu.oop.dao: Veritabanı sorgularının (Insert, Update, Delete) yapıldığı katman.

com.comu.oop.database: Veritabanı bağlantı ayarları (Connection).

com.comu.oop.view: Swing arayüz kodları.

com.comu.oop.Main: Programın giriş noktası ve Konsol menüsü.

Temel Özellikler
Kullanıcı Listeleme: Veritabanındaki tüm kullanıcıları anlık görüntüleme.

Kullanıcı Ekleme: Yeni ad, soyad ve email bilgileriyle kayıt.

Akıllı Güncelleme: Sadece değiştirilmek istenen alanları güncelleyebilme (Boş geçilen alanlar eski değerini korur).

Kullanıcı Silme: ID üzerinden veri silme.

Hibrit Çalışma: Aynı uygulama üzerinden hem konsol hem görsel panel kullanımı.

Kurulum ve Çalıştırma
Veritabanı Hazırlığı: MySQL üzerinde users tablosunu oluşturun:

CREATE DATABASE odev1_db;
USE odev1_db;

CREATE TABLE Users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(250) NOT NULL,
    last_name VARCHAR(250) NOT NULL,
    email VARCHAR(250) NOT NULL
)
Bağlantı Ayarları: DatabaseConnection.java içindeki URL, USER ve PASSWORD alanlarını kendi yerel ayarlarınıza göre güncelleyin.

Çalıştırma: Main.java dosyasını çalıştırın ve konsoldaki menüden istediğiniz işlemi seçin.

Geliştirici
Adı: Melihcan Kaya

Okul: Çanakkale Onsekiz Mart Üniversitesi (ÇOMÜ)
