# 📚 BanSach API — Hệ thống quản lý bán sách

> RESTful API backend cho ứng dụng bán sách trực tuyến, xây dựng bằng Spring Boot 3.2 với xác thực JWT và phân quyền theo vai trò (RBAC).

---

## 📋 Mục lục

- [Tổng quan](#-tổng-quan)
- [Tech Stack](#-tech-stack)
- [Yêu cầu hệ thống](#-yêu-cầu-hệ-thống)
- [Cài đặt & Khởi chạy](#-cài-đặt--khởi-chạy)
- [Cấu hình](#-cấu-hình)
- [Tài khoản mặc định](#-tài-khoản-mặc-định)
- [API Endpoints](#-api-endpoints)
- [Cấu trúc dự án](#-cấu-trúc-dự-án)
- [Mô hình dữ liệu](#-mô-hình-dữ-liệu)
- [Xử lý lỗi](#-xử-lý-lỗi)
- [Lưu ý bảo mật](#-lưu-ý-bảo-mật)

---

## 🔍 Tổng quan

BanSach API cung cấp các chức năng cốt lõi cho một hệ thống bán sách trực tuyến:

- **Xác thực & Phân quyền**: JWT-based authentication với hai vai trò `ADMIN` và `CUSTOMER`
- **Quản lý thể loại sách**: CRUD đầy đủ, chỉ ADMIN mới có thể tạo/sửa/xóa
- **Quản lý sản phẩm (sách)**: CRUD kèm upload ảnh bìa, tìm kiếm theo tên, lọc theo thể loại
- **Quản lý người dùng**: ADMIN toàn quyền quản lý tài khoản
- **Upload file**: Lưu trữ ảnh sản phẩm local, hỗ trợ file tối đa 200MB

---

## 🛠 Tech Stack

| Thành phần        | Công nghệ                        |
|-------------------|----------------------------------|
| Runtime           | Java 17                          |
| Framework         | Spring Boot 3.2.5                |
| Security          | Spring Security + JWT (jjwt 0.11.5) |
| ORM               | Spring Data JPA + Hibernate      |
| Database          | MySQL 8                          |
| Mapping           | MapStruct 1.6.3                  |
| Boilerplate       | Lombok 1.18.32                   |
| Validation        | Jakarta Bean Validation          |
| Build Tool        | Maven (Wrapper 3.9.11)           |

---

## 💻 Yêu cầu hệ thống

- **JDK** 17 trở lên
- **MySQL** 8.0 trở lên
- **Maven** 3.9+ (hoặc dùng `./mvnw` đi kèm, không cần cài riêng)

---

## 🚀 Cài đặt & Khởi chạy

### 1. Clone dự án

```bash
git clone https://github.com/your-username/bansach.git
cd bansach
```

### 2. Tạo database MySQL

```sql
CREATE DATABASE qlbansach CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 3. Cấu hình kết nối

Chỉnh sửa file `src/main/resources/application.yaml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/qlbansach
    username: your_username
    password: your_password
```

### 4. Build & chạy

```bash
# Linux / macOS
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

Ứng dụng sẽ khởi động tại: **`http://localhost:8088`**

> Lần đầu chạy, hệ thống tự động tạo schema database (`ddl-auto: update`) và seed 2 tài khoản mặc định.

---

## ⚙️ Cấu hình

Toàn bộ cấu hình nằm trong `src/main/resources/application.yaml`:

```yaml
server:
  port: 8088                          # Port mặc định

spring:
  datasource:
    url: jdbc:mysql://localhost:3306/qlbansach
    username: root
    password: your_password
  jpa:
    hibernate:
      ddl-auto: update                # Tự tạo/cập nhật bảng khi khởi động
  servlet:
    multipart:
      max-file-size: 200MB            # Giới hạn kích thước file upload

app:
  jwt:
    secret: your_jwt_secret_key       # Khóa bí mật ký JWT (nên dùng ≥ 32 ký tự ngẫu nhiên)
    expiration: 86400000              # Thời hạn token: 24 giờ (ms)

cors:
  allowed-origins: http://localhost:3000,http://127.0.0.1:3000  # Origins được phép gọi API
```

---

## 👤 Tài khoản mặc định

Được tạo tự động khi ứng dụng khởi động lần đầu:

| Vai trò    | Tài khoản  | Mật khẩu  |
|------------|------------|-----------|
| `ADMIN`    | `admin`    | `admin123` |
| `CUSTOMER` | `customer` | `123456`  |

> ⚠️ **Khuyến nghị**: Đổi mật khẩu mặc định ngay sau khi deploy lên môi trường production.

---

## 📡 API Endpoints

Base URL: `http://localhost:8088/api`

Các endpoint yêu cầu xác thực phải gửi kèm header:
```
Authorization: Bearer <JWT_TOKEN>
```

---

### 🔐 Auth — `/api/auth`

| Method | Endpoint            | Mô tả                        | Auth yêu cầu |
|--------|---------------------|------------------------------|--------------|
| `POST` | `/auth/login`       | Đăng nhập, trả về JWT token  | Không        |
| `POST` | `/auth/register`    | Đăng ký tài khoản CUSTOMER   | Không        |

**Login Request:**
```json
{
  "taiKhoan": "admin",
  "matKhau": "admin123"
}
```

**Login Response:**
```json
{
  "code": 1000,
  "result": {
    "idNd": 1,
    "hoten": "Administrator",
    "taikhoan": "admin",
    "quyen": "ADMIN",
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "message": "Đăng nhập thành công!"
  }
}
```

---

### 📂 Thể loại — `/api/theloai`

| Method   | Endpoint          | Mô tả                  | Auth yêu cầu |
|----------|-------------------|------------------------|--------------|
| `GET`    | `/theloai`        | Lấy danh sách thể loại | Không        |
| `GET`    | `/theloai/{id}`   | Lấy chi tiết thể loại  | Không        |
| `POST`   | `/theloai`        | Tạo thể loại mới       | ADMIN        |
| `PUT`    | `/theloai/{id}`   | Cập nhật thể loại      | ADMIN        |
| `DELETE` | `/theloai/{id}`   | Xóa thể loại           | ADMIN        |

**Create/Update Request:**
```json
{
  "tenTheLoai": "Văn học Việt Nam"
}
```

---

### 📖 Sản phẩm — `/api/sanpham`

| Method   | Endpoint                        | Mô tả                          | Auth yêu cầu |
|----------|---------------------------------|--------------------------------|--------------|
| `GET`    | `/sanpham`                      | Lấy toàn bộ sản phẩm          | Không        |
| `GET`    | `/sanpham/{id}`                 | Lấy chi tiết sản phẩm         | Không        |
| `GET`    | `/sanpham/theloai/{idTheLoai}`  | Lọc sản phẩm theo thể loại    | Không        |
| `GET`    | `/sanpham/search?keyword={kw}`  | Tìm kiếm sản phẩm theo tên    | Không        |
| `POST`   | `/sanpham`                      | Tạo sản phẩm mới (multipart)  | ADMIN        |
| `PUT`    | `/sanpham/{id}`                 | Cập nhật sản phẩm (multipart) | ADMIN        |
| `DELETE` | `/sanpham/{id}`                 | Xóa sản phẩm                  | ADMIN        |

**Create Request** (`multipart/form-data`):
- Part `sanpham` (JSON):
```json
{
  "tenSp": "Dế Mèn Phiêu Lưu Ký",
  "idTheLoai": 1,
  "giaSp": 85000,
  "giaKm": 72000,
  "soLuong": 100,
  "mota": "Tác phẩm kinh điển của Tô Hoài"
}
```
- Part `file` (tùy chọn): File ảnh bìa sách

---

### 👥 Người dùng — `/api/nguoidung`

> Toàn bộ nhóm endpoint này yêu cầu quyền **ADMIN**.

| Method   | Endpoint              | Mô tả                        |
|----------|-----------------------|------------------------------|
| `GET`    | `/nguoidung`          | Lấy danh sách người dùng     |
| `GET`    | `/nguoidung/{id}`     | Lấy chi tiết người dùng      |
| `POST`   | `/nguoidung/admin`    | Tạo tài khoản ADMIN mới      |
| `PUT`    | `/nguoidung/{id}`     | Cập nhật thông tin người dùng|
| `DELETE` | `/nguoidung/{id}`     | Xóa người dùng               |

---

## 🗂 Cấu trúc dự án

```
src/main/java/com/app/bansach/
├── config/
│   ├── CorsConfig.java             # Cấu hình CORS
│   ├── DataInitializer.java        # Seed dữ liệu mặc định khi khởi động
│   └── SecurityConfig.java         # Cấu hình Spring Security + JWT filter
│
├── controller/
│   ├── AuthController.java         # Đăng nhập / Đăng ký
│   ├── TheLoaiController.java      # CRUD thể loại
│   ├── SanPhamController.java      # CRUD sản phẩm + upload ảnh
│   └── NguoiDungController.java    # Quản lý người dùng (Admin only)
│
├── service/
│   ├── AuthService.java            # Business logic xác thực
│   ├── TheLoaiService.java         # Business logic thể loại
│   ├── SanPhamService.java         # Business logic sản phẩm
│   ├── NguoiDungService.java       # Business logic người dùng
│   ├── FileUploadService.java      # Xử lý upload file
│   ├── JwtAuthenticationFilter.java# Filter đọc & xác thực JWT mỗi request
│   └── TokenExtractor.java         # Helper trích xuất token từ header
│
├── entity/
│   ├── NguoiDung.java              # Bảng nguoidung
│   ├── TheLoai.java                # Bảng theloai
│   └── SanPham.java                # Bảng sanpham
│
├── dto/
│   ├── Request/                    # DTOs nhận dữ liệu từ client
│   └── Response/                   # DTOs trả dữ liệu về client
│
├── mapper/
│   ├── NguoiDungMapper.java        # MapStruct mapper
│   ├── TheLoaiMapper.java
│   └── SanPhamMapper.java
│
├── repository/
│   ├── NguoiDungRepository.java
│   ├── TheLoaiRepository.java
│   └── SanPhamRepository.java
│
├── exception/
│   ├── AppException.java           # Custom exception
│   ├── ErrorCode.java              # Enum mã lỗi tập trung
│   └── GlobalExceptionHandler.java # @ControllerAdvice xử lý lỗi toàn cục
│
├── enums/
│   └── UserRole.java               # ADMIN | CUSTOMER
│
└── util/
    └── JwtUtil.java                # Generate / validate / parse JWT
```

---

## 🗃 Mô hình dữ liệu

```
┌──────────────┐         ┌──────────────┐
│  nguoidung   │         │   theloai    │
├──────────────┤         ├──────────────┤
│ idNd (PK)    │         │ idTheLoai(PK)│
│ hoten        │         │ tenTheLoai   │
│ dienthoai    │         │ createdAt    │
│ email        │         │ updatedAt    │
│ taikhoan     │         └──────┬───────┘
│ matkhau      │                │ 1
│ quyen        │                │
│ createdAt    │                │ N
│ updatedAt    │         ┌──────▼───────┐
└──────────────┘         │   sanpham    │
                         ├──────────────┤
                         │ idSp (PK)    │
                         │ tenSp        │
                         │ giaSp        │
                         │ giaKm        │
                         │ anhSp        │
                         │ mota         │
                         │ soLuong      │
                         │ idTheLoai(FK)│
                         │ createdAt    │
                         │ updatedAt    │
                         └──────────────┘
```

---

## ⚠️ Xử lý lỗi

Tất cả lỗi đều trả về định dạng chuẩn:

```json
{
  "code": 4001,
  "message": "Không tìm thấy sản phẩm"
}
```

Bảng mã lỗi chính:

| Code | Ý nghĩa                              |
|------|--------------------------------------|
| 1000 | Thành công                           |
| 2001 | Sai tài khoản hoặc mật khẩu         |
| 2002 | Tài khoản đã tồn tại                 |
| 2003 | Email đã tồn tại                     |
| 2005 | Token không hợp lệ                   |
| 2006 | Token đã hết hạn                     |
| 2007 | Không có quyền truy cập              |
| 3001 | Không tìm thấy thể loại              |
| 3002 | Thể loại đã tồn tại                  |
| 4001 | Không tìm thấy sản phẩm              |
| 4002 | Sản phẩm đã tồn tại                  |
| 5001 | Không tìm thấy người dùng            |
| 7001 | Lỗi khi upload file                  |
| 9999 | Lỗi không xác định (server error)    |

---

## 🔒 Lưu ý bảo mật

Trước khi deploy lên production, cần thực hiện các bước sau:

1. **Đổi JWT secret** — Giá trị trong `application.yaml` chỉ là ví dụ, phải thay bằng một chuỗi ngẫu nhiên đủ mạnh (≥ 256-bit). Nên dùng biến môi trường thay vì hardcode:
   ```yaml
   app:
     jwt:
       secret: ${JWT_SECRET}
   ```

2. **Đổi mật khẩu DB** — Không commit password thật vào source code.

3. **Hạn chế CORS** — Cập nhật `cors.allowed-origins` chỉ cho phép domain frontend thật sự.

4. **Giới hạn file upload** — 200MB là rất lớn cho ảnh bìa sách, cân nhắc giảm xuống còn 5–10MB.

5. **Cấu hình HTTPS** — Bắt buộc dùng TLS trên production để bảo vệ JWT token khi truyền qua mạng.

6. **Tắt `show-sql: true`** — Không nên bật SQL logging trên production vì ảnh hưởng hiệu năng và có thể lộ dữ liệu nhạy cảm trong log.