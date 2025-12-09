# Eater API

Basit bir Spring Boot REST API örneği.

## Kurulum
- Gereksinimler: Java 17, Maven, PostgreSQL.
- Ortam değişkenlerini ayarlayın: `cp env.example .env` ve kendi değerlerinizi girin.
- Uygulamayı çalıştırın: `./mvnw spring-boot:run`

## Ortam değişkenleri
- `DB_URL`: JDBC bağlantı adresi.
- `DB_USERNAME`: Veritabanı kullanıcı adı.
- `DB_PASSWORD`: Veritabanı parolası.
- `JPA_DDL_AUTO`: Hibernate şema stratejisi (örn. `update`).
- `JPA_SHOW_SQL`: SQL logları (`true/false`).
- `HIBERNATE_FORMAT_SQL`: SQL formatlama (`true/false`).

`application.yml` dosyası `.env` dosyasını otomatik olarak okur. `.env` dosyasını sürüm kontrolüne eklemeyin.

