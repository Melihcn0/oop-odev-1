# Kullanıcı Yönetim Sistemi (Java CRUD)

Çanakkale Onsekiz Mart Üniversitesi (ÇOMÜ) Nesneye Yönelik Programlama dersi kapsamında geliştirilen; hem konsol menüsü hem de görsel arayüz (Swing) destekli, Maven tabanlı kullanıcı yönetim uygulaması.

## Kullanılan Teknolojiler

- **Dil:** Java SE (Maven)
- **Veritabanı:** MySQL
- **Veri Erişimi:** JDBC
- **Arayüz:** Java Swing & AWT
- **Mimari:** Katmanlı Mimari (DAO Pattern)

## Proje Yapısı

- `com.comu.oop.model`: Kullanıcı varlık sınıfı (`Entity`).
- `com.comu.oop.dao`: Veritabanı CRUD işlemlerini yöneten katman.
- `com.comu.oop.database`: Bağlantı yönetimi (`DatabaseConnection`).
- `com.comu.oop.view`: Java Swing arayüz bileşenleri.
- `com.comu.oop.Main`: Uygulama giriş noktası ve konsol menüsü.

## Özellikler

- **Listeleme:** Kayıtlı kullanıcıları anlık görüntüleme.
- **Ekleme:** Ad, soyad ve e-posta bilgileriyle yeni kullanıcı kaydı.
- **Kısmi Güncelleme:** Yalnızca değişen alanların güncellenmesi; boş bırakılan alanların mevcut değerini koruması.
- **Silme:** `id` üzerinden kayıt silme.
- **Çift Mod:** Konsol menüsü ve Swing panelinin birlikte kullanılabilmesi.

## Kurulum ve Çalıştırma

### 1. Veritabanı Hazırlığı

MySQL üzerinde veritabanı ve tabloyu oluşturun:

```sql
CREATE DATABASE odev1_db;
USE odev1_db;

CREATE TABLE Users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(250) NOT NULL,
    last_name VARCHAR(250) NOT NULL,
    email VARCHAR(250) NOT NULL,
);
