# 🦷 Ortodonti Hasta Takip Sistemi

Ortodonti Hasta Takip Sistemi; hasta kayıtlarını, tedavi detaylarını, randevuları ve plak/fotoğraf takibini yönetmek amacıyla **Java Swing** ve **MySQL (JDBC)** kullanılarak geliştirilmiş masaüstü uygulamasıdır.

## 📌 Özellikler ve Modüller
- **Giriş & Ana Panel:** `GİRİŞEKRANI`, `ANAPANEL` (mevcut akış korunmuştur)
- **Hasta Yönetimi:** `HastaEkle`, `HASTALİSTELE`, `HASTADETAYI`
- **Randevu Yönetimi:** `RANDEVUYÖNETİMİ` (randevu oluşturma ve takip)
- **Görsel Takip:** `FOTOĞRAFTAKİBİ` (dosya seçici ile oturum/tablo bazlı önizleme ve plak no kaydı)
- **Bağlantı & Test:** `DBConnection.java`, `TestConnection.java`

## 🔒 Veritabanı ve Kod İyileştirmeleri
- SQL Injection riskine karşı JDBC sorgularında **`PreparedStatement`** kullanımı.
- `randevular` tablosundaki not alanı ile uyumlu **`notlar`** sütunu üzerinden `INSERT` akışı.
- MySQL `DATE` alanları için **`YYYY-MM-DD`** tarih formatı uyumu.
- Gereksiz `PreparedStatement.java` sınıfı repodan kaldırıldı.

## 🛠️ Teknolojiler
- **Dil:** Java (JDK)
- **Arayüz:** Java Swing (Apache NetBeans GUI Builder — `.java` ve `.form` dosyaları)
- **Veritabanı:** MySQL
- **Sürücü:** MySQL Connector/J (`mysql-connector-j-9.6.0.jar`)

## 📂 Proje Yapısı
```text
OrtodontiHastaTakipSistemi/
├── src/
│   └── ortodonti/hasta/takip/sistemi/
│       ├── ANAPANEL.java / .form
│       ├── DBConnection.java
│       ├── FOTOĞRAFTAKİBİ.java / .form
│       ├── GİRİŞEKRANI.java / .form
│       ├── HASTADETAYI.java / .form
│       ├── HASTALİSTELE.java / .form
│       ├── HastaEkle.java / .form
│       ├── RANDEVUYÖNETİMİ.java / .form
│       └── TestConnection.java
└── build.xml
