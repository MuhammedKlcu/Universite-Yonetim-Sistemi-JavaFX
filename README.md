#  Üniversite Yönetim ve Not Sistemi (JavaFX & SQLite)

Bu proje, JavaFX mimarisi ve SQLite veri tabanı kullanılarak geliştirilmiş, 3 farklı kullanıcı rolüne (Admin, Hoca, Öğrenci) sahip bir **Üniversite Not ve Ders Yönetim Sistemi** uygulamasıdır.

Sistem, nesne yönelimli programlama (OOP) prensiplerine uygun, katmanlı yapıda ve modüler (`module-info`) olarak sıfırdan ve hatasız bir şekilde inşa edilmiştir.

---

##  Öne Çıkan Özellikler & Rol Yönetimi

Uygulama, giriş yapan kullanıcının rolüne göre arayüzü dinamik olarak şekillendirir:

* ** Admin (Yönetici) Modülü:** * Sisteme yeni Hoca ve Öğrenci hesapları tanımlayabilir.
    * Mevcut tüm dersleri ve girilen bütün notları tek ekrandan izleyebilir.
* ** Hoca Modülü:**
    * Yeni akademik ders kodları ve ders isimleri oluşturabilir.
    * Öğrenci numarası ve ders kodu eşleştirmesi yaparak sisteme sınav notları girebilir/güncelleyebilir.
* ** Öğrenci Modülü:**
    * Sistemde açık olan tüm dersleri listeleyebilir.
    * Yalnızca kendi öğrenci numarasına ait sınav notlarını güvenli bir şekilde görüntüleyebilir.

---

##  Kullanılan Teknolojiler

* **Dil:** Java 17+
* **Arayüz Teknolojisi:** JavaFX (FXML tabanlı dinamik tasarım)
* **Veri Tabanı:** SQLite (Gömülü, harici bir sunucu kurulumu gerektirmez)
* **Bağımlılık Yönetimi:** Maven (Kütüphanelerin otomatik çekilmesi için)

---

##  Proje Klasör Yapısı

```text
UniversiteyeGirisSistemi/
├── src/
│   └── sistem/
│       ├── Main.java              # Uygulama giriş noktası ve DB ilklendirici
│       ├── SistemKontrol.java     # FXML Kontrolcü (İş mantığı ve SQL sorguları)
│       └── arayuz.fxml            # JavaFX Görsel Arayüz Tasarım Dosyası
├── module-info.java               # Java Modül ve Güvenlik Ayarları
└── universite.db                  # Otomatik oluşturulan SQLite Veri Tabanı