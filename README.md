# 🎬 Film & TV Arşivi API Uygulaması

Bu proje, Java Spring Boot ve HTML/JS ile geliştirilmiş, kullanıcıların favori film ve dizilerini yönetebileceği tam işlevsel bir içerik arşiv sistemidir.

## 👨‍💻 Geliştirici

**Veysel Murat Oksak**  
Java & Backend Developer

---

## 🚀 Özellikler

- ✅ Film/dizi içerik ekleme, silme, güncelleme
- ✅ İçerik listesi filtreleme (tür, tip, IMDB puanı, kategori, favori)
- ✅ Sayfalama (pagination) desteği
- ✅ Afiş (poster) görseli ekleme ve gösterme
- ✅ Favori içerik işaretleme
- ✅ Kullanıcı kayıt ve giriş sistemi (şifreli)
- ✅ JSON & CSV dışa aktarım
- ✅ Responsive HTML/JS arayüz (SweetAlert2 destekli)

---

## 🛠️ Kullanılan Teknolojiler

- Java 17+
- Spring Boot 3.x
- Spring Security (şifreli kayıt)
- MySQL
- Lombok
- HTML + JavaScript + SweetAlert2
- Maven

---

## ⚙️ Kurulum

### 1. Veritabanı

```sql
CREATE DATABASE filmarsivi;
```

### 2. `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/filmarsivi?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=senin_sifren
```

### 3. Uygulama Başlatma

```bash
mvn spring-boot:run
```

---

## 🔐 Giriş & Kayıt

- `login.html` → Giriş ekranı
- `kayit.html` → Kayıt ekranı (otomatik giriş sağlar)
- Giriş başarılıysa `liste.html` sayfasına yönlendirilir

---

## 📦 REST API Uç Noktaları

| Endpoint | Açıklama |
|----------|----------|
| `GET /api/icerikler` | Tüm içerikleri getirir |
| `GET /api/icerikler/favoriler` | Favori içerikleri getirir |
| `POST /api/icerikler` | Yeni içerik ekleme |
| `PUT /api/icerikler/{id}` | İçerik güncelleme |
| `DELETE /api/icerikler/{id}` | İçerik silme |
| `GET /api/icerikler/export/json` | JSON dışa aktarım |
| `GET /api/icerikler/export/csv` | CSV dışa aktarım |
| `POST /api/kullanici/kayit` | Kullanıcı kaydı |
| `POST /api/login` | Kullanıcı girişi |

---

## 🖼️ Ekran Görüntüleri (Opsiyonel)

> `screenshots/` klasörüne kayıt.html, login.html, liste.html gibi ekran görüntüleri eklenebilir.

---

## 📄 Lisans

Bu proje açık kaynaklıdır. Geliştirici: **Veysel Murat Oksak**
