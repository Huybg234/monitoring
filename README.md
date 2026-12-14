# Quản lý sinh viên

Spring Boot 3, Spring Data JPA, MySQL 8, Java 17.

## Chạy project

1. Mở `database/student_management.sql` bằng MySQL Workbench và chạy toàn bộ file để tạo database, bảng và dữ liệu mẫu.
2. Khai báo tài khoản MySQL rồi chạy (PowerShell):

   ```powershell
   $env:DB_USERNAME = "root"
   $env:DB_PASSWORD = "<mật khẩu MySQL của bạn>"
   mvn spring-boot:run
   ```

3. Mở http://localhost:8080

Chạy test (dùng H2 trong bộ nhớ, không cần MySQL): `mvn test`

## API

| Method | URL | Chức năng |
|---|---|---|
| GET | `/api/students?keyword=` | Danh sách, tìm theo mã, tên, lớp |
| GET | `/api/students/{id}` | Chi tiết |
| POST | `/api/students` | Thêm |
| PUT | `/api/students/{id}` | Sửa |
| DELETE | `/api/students/{id}` | Xoá |

Body khi thêm và sửa (`email`, `phone` có thể bỏ trống):

```json
{
  "studentCode": "SV010",
  "fullName": "Phạm Minh Dũng",
  "dateOfBirth": "2004-05-20",
  "gender": "MALE",
  "className": "CNTT01",
  "email": "dung@example.com",
  "phone": "0900000010"
}
```

Lỗi trả về dạng `{"message": "..."}`: 400 dữ liệu sai, 404 không tìm thấy, 409 trùng mã hoặc email.

## Cấu trúc mã nguồn

```
src/main/java/com/example/student
├── config       GlobalExceptionHandler: cấu hình xử lý lỗi chung
├── controller   Nhận request, trả response
├── service      Xử lý nghiệp vụ
├── repository   Truy vấn database
├── entity       Lớp ánh xạ với bảng students
├── dto          Dữ liệu client gửi lên
└── exception    Các lỗi nghiệp vụ
```
