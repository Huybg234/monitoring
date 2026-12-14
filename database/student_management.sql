-- =====================================================
-- Quản lý sinh viên - MySQL 8.0.16 trở lên
-- File chạy lại nhiều lần được, không xoá dữ liệu đang có.
-- =====================================================
SET NAMES utf8mb4;

CREATE DATABASE IF NOT EXISTS student_management
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE student_management;

CREATE TABLE IF NOT EXISTS students (
    id            BIGINT       NOT NULL AUTO_INCREMENT,
    student_code  VARCHAR(20)  NOT NULL COMMENT 'Mã sinh viên',
    full_name     VARCHAR(100) NOT NULL COMMENT 'Họ và tên',
    date_of_birth DATE         NOT NULL COMMENT 'Ngày sinh',
    gender        VARCHAR(10)  NOT NULL COMMENT 'MALE, FEMALE, OTHER',
    class_name    VARCHAR(50)  NOT NULL COMMENT 'Lớp',
    email         VARCHAR(100) NULL,
    phone         VARCHAR(15)  NULL,
    created_at    TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at    TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT uk_students_code   UNIQUE (student_code),
    CONSTRAINT uk_students_email  UNIQUE (email),
    CONSTRAINT ck_students_gender CHECK (gender IN ('MALE', 'FEMALE', 'OTHER'))
) ENGINE = InnoDB;

-- Dữ liệu mẫu (bỏ qua nếu mã sinh viên đã tồn tại)
INSERT INTO students (student_code, full_name, date_of_birth, gender, class_name, email, phone)
VALUES
    ('SV001', 'Nguyễn Văn An',  '2004-03-15', 'MALE',   'CNTT01', 'an.nguyen@example.com', '0900000001'),
    ('SV002', 'Trần Thị Bình',  '2004-07-22', 'FEMALE', 'CNTT01', 'binh.tran@example.com', '0900000002'),
    ('SV003', 'Lê Hoàng Cường', '2003-11-05', 'MALE',   'CNTT02', 'cuong.le@example.com',  NULL)
ON DUPLICATE KEY UPDATE id = id;
