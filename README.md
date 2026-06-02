# Plates - Pilates & Fitness Studio Management System

Spring Boot tabanli Pilates ve Fitness Stuadyo Yonetim Sistemi. PostgreSQL veritabani, JWT tabanli guvenlik ve modern responsive frontend icermektedir.

## Teknolojiler

- Java 17
- Spring Boot 3.3.0
- Spring Security 6 + JWT
- Spring Data JPA
- PostgreSQL 16
- Docker & Docker Compose
- Gradle
- OpenAPI / Swagger
- HTML5, CSS3, JavaScript

## Proje Kurulumu

### Gereksinimler

- JDK 17+
- Docker Desktop
- Gradle (wrapper dahil)

### 1. Repoyu Klonla

```bash
git clone https://github.com/sudebasel/plates-membership-system.git
cd plates-membership-system
```

### 2. Docker ile PostgreSQL Baslat

```bash
docker-compose up -d
```

### 3. Uygulamayi Calistir

```bash
./gradlew bootRun
```

Veya Gradle wrapper yerine:

```bash
gradlew.bat bootRun
```

### 4. Uygulamaya Erisim

- Web Arayuzu: http://localhost:8081
- Swagger UI: http://localhost:8081/swagger-ui.html
- API Docs: http://localhost:8081/v3/api-docs

## PostgreSQL Baglantisi

| Parametre | Deger |
|-----------|-------|
| Host | localhost |
| Port | 5432 |
| Database | pilatesdb |
| Username | postgres |
| Password | postgres |

JDBC URL: `jdbc:postgresql://localhost:5432/pilatesdb`

## JWT Login ve Token Kullanimi

### Admin Girisi

```bash
curl -X POST http://localhost:8081/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"admin@plates.com","password":"admin123"}'
```

### Kullanici Kaydi

```bash
curl -X POST http://localhost:8081/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email":"user@example.com",
    "password":"password123",
    "firstName":"Ali",
    "lastName":"Veli",
    "phone":"5551234567",
    "gender":"MALE"
  }'
```

### Token ile API Cagrisi

```bash
curl -X GET http://localhost:8081/api/users \
  -H "Authorization: Bearer <TOKEN>"
```

## Swagger Kullanimi

Swagger UI uzerinden tum API endpointlerini test edebilirsiniz:

1. http://localhost:8081/swagger-ui.html adresine gidin
2. `/api/auth/login` endpointi ile giris yapin
3. Donen token'i authorize butonuna tiklayip `Bearer <token>` formatinda girin
4. Tum endpointleri test edebilirsiniz

## Postman Test Ornekleri

### Egitmenleri Listele (GET - Herkes)

```
GET http://localhost:8081/api/trainers
```

### Yeni Egitmen Ekle (POST - Sadece ADMIN)

```
POST http://localhost:8081/api/trainers
Authorization: Bearer <admin_token>
Content-Type: application/json

{
  "firstName": "Test",
  "lastName": "Trainer",
  "email": "test@plates.com",
  "specialization": "Yoga",
  "experienceYears": 5,
  "gender": "FEMALE",
  "notes": "Test trainer",
  "hourlyRate": 300
}
```

### Rezervasyon Olustur (POST - Sadece ADMIN)

```
POST http://localhost:8081/api/reservations
Authorization: Bearer <admin_token>
Content-Type: application/json

{
  "reservationDateTime": "2024-12-01T10:00:00",
  "participantCount": 1,
  "userId": 1,
  "trainerId": 1,
  "serviceId": 1
}
```

### Odeme Olustur (POST - Sadece ADMIN)

```
POST http://localhost:8081/api/payments
Authorization: Bearer <admin_token>
Content-Type: application/json

{
  "amount": 899.0,
  "paymentMethod": "CREDIT_CARD",
  "transactionId": "TXN123456",
  "userId": 1,
  "membershipPackageId": 1
}
```

## Rol Sistemi

| Rol | Yetkiler |
|-----|----------|
| **USER** | Sadece GET islemleri (listeleme, goruntuleme) |
| **ADMIN** | POST, PUT, DELETE islemleri (ekleme, guncelleme, silme) |

Varsayilan admin hesabi:
- Email: `admin@plates.com`
- Sifre: `admin123`

Swagger endpointleri ve frontend static dosyalari public olarak erisime aciktir.

## Otomatik Veri Ekleme (Data Seed)

Uygulama ilk calistiginda asagidaki veriler otomatik eklenir:

- **5 Erkek Egitmen**: Ahmet Yilmaz, Mehmet Kaya, Burak Demir, Can Ozturk, Emre Sahin
- **5 Kadin Egitmen**: Ayse Kara, Fatma Aydin, Zeynep Celik, Elif Yildiz, Selin Arslan
- **5 Uyelik Paketi**: Standart Aylik, Standart 3 Aylik, Gold Aylik, Gold 3 Aylik, Platinum Yillik
- **5 Hizmet**: Reformer Pilates, Grup Dersleri, Yoga, Stretching, Functional Training

## Proje Yapisi

```
com.perfumestore
├── entity          # JPA entity siniflari
├── repository      # JPA repository interface'leri
├── service
│   ├── abstracts   # Service interface'leri
│   └── concretes   # Service implementasyonlari
├── controller      # REST API controller'lari
├── dto
│   ├── request     # Request DTO'lari
│   └── response    # Response DTO'lari
├── exception       # Global exception handling
├── security        # JWT ve Spring Security
├── config          # SecurityConfig
├── mapper          # Entity-DTO mapper'lari
├── rules           # Is kurallari
└── data            # Data seed runner
```

## Is Kurallari

- Ayni saatte iki rezervasyon yapilamaz
- Platinum uyeler rezervasyonlarda onceliklidir
- Odeme ve rezervasyon islemleri transactional olarak calisir
- Hata durumunda otomatik rollback gerceklesir

## API Endpointleri

| Endpoint | Metot | Yetki | Aciklama |
|----------|-------|-------|----------|
| /api/auth/register | POST | Public | Kullanici kaydi |
| /api/auth/login | POST | Public | Giris yapma |
| /api/users | GET | USER/ADMIN | Tum kullanicilar |
| /api/users | POST | ADMIN | Kullanici ekle |
| /api/trainers | GET | USER/ADMIN | Tum egitmenler |
| /api/trainers | POST | ADMIN | Egitmen ekle |
| /api/membership-packages | GET | USER/ADMIN | Tum paketler |
| /api/membership-packages | POST | ADMIN | Paket ekle |
| /api/services | GET | USER/ADMIN | Tum hizmetler |
| /api/services | POST | ADMIN | Hizmet ekle |
| /api/reservations | GET | USER/ADMIN | Tum rezervasyonlar |
| /api/reservations | POST | ADMIN | Rezervasyon olustur |
| /api/payments | GET | USER/ADMIN | Tum odemeler |
| /api/payments | POST | USER/ADMIN | Paket satin alma |

## Lisans

Bu proje egitim amaclidir.
