# Lab 5 - Java 6: REST API

## Cấu trúc dự án

```
Lab5_java6/
├── bai1/   - REST Consumer với HttpURLConnection (Java thuần)
├── bai2/   - Swing CRUD App + REST API (Firebase)
├── bai3/   - Spring Boot REST API cơ bản (in-memory)
└── bai4/   - Spring Boot REST API nâng cao (SQL Server)
```

---

## Bài 1: HttpURLConnection REST Client

**Chạy:**
```bash
cd bai1
mvn compile exec:java -Dexec.mainClass="com.poly.lab5.RestClient"
```

> Lưu ý: Thay `<<key>>` trong `RestClient.java` bằng key thực từ Firebase sau khi POST.

---

## Bài 2: Swing CRUD App

**Yêu cầu:** Jackson `jackson-databind 2.18.3`, Lombok

**Chạy:**
```bash
cd bai2
mvn package
java -jar target/lab5-bai2-1.0-SNAPSHOT.jar
```

**Tương tác:**
- Khởi động: tự động tải danh sách sinh viên
- Double-click vào dòng trong bảng: load lên form
- Create: thêm mới
- Update: cập nhật (cần chọn dòng trước)
- Delete: xóa (cần chọn dòng trước)
- Reset: xóa trắng form

---

## Bài 3: Spring Boot REST API cơ bản (in-memory)

**Chạy:**
```bash
cd bai3
mvn spring-boot:run
```

**Endpoints tại `http://localhost:8080`:**

| Method | URL | Mô tả |
|--------|-----|-------|
| GET    | /students.json | Lấy tất cả |
| GET    | /students/{key}.json | Lấy theo key |
| POST   | /students.json | Tạo mới |
| PUT    | /students/{key}.json | Cập nhật |
| DELETE | /students/{key}.json | Xóa |

---

## Bài 4: Spring Boot REST API với SQL Server

**Chuẩn bị CSDL:** Chạy file `src/main/resources/schema.sql` trên SQL Server

**Cấu hình kết nối** trong `application.properties`:
```properties
spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=JavaDB;encrypt=true;trustServerCertificate=true
spring.datasource.username=sa
spring.datasource.password=YOUR_PASSWORD
```

**Chạy:**
```bash
cd bai4
mvn spring-boot:run
```

**Kiểm thử với Postman:**

| Method | URL | Body |
|--------|-----|------|
| GET    | http://localhost:8080/students | - |
| GET    | http://localhost:8080/students/SV001 | - |
| POST   | http://localhost:8080/students | `{"id":"SV005","name":"Test","gender":true,"mark":7.0}` |
| PUT    | http://localhost:8080/students/SV005 | `{"id":"SV005","name":"Updated","gender":false,"mark":8.0}` |
| DELETE | http://localhost:8080/students/SV005 | - |
