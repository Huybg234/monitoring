package com.example.student.dto;

import com.example.student.entity.Gender;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

/** Dữ liệu client gửi lên khi thêm hoặc sửa sinh viên. */
public record StudentRequest(
        @NotBlank(message = "Mã sinh viên không được để trống")
        @Size(max = 20, message = "Mã sinh viên tối đa 20 ký tự")
        String studentCode,

        @NotBlank(message = "Họ tên không được để trống")
        @Size(max = 100, message = "Họ tên tối đa 100 ký tự")
        String fullName,

        @NotNull(message = "Ngày sinh không được để trống")
        @Past(message = "Ngày sinh phải ở trong quá khứ")
        LocalDate dateOfBirth,

        @NotNull(message = "Giới tính không được để trống")
        Gender gender,

        @NotBlank(message = "Lớp không được để trống")
        @Size(max = 50, message = "Lớp tối đa 50 ký tự")
        String className,

        @Email(message = "Email không hợp lệ")
        @Size(max = 100, message = "Email tối đa 100 ký tự")
        String email,

        @Pattern(regexp = "^$|^\\+?[0-9]{9,14}$", message = "Số điện thoại không hợp lệ")
        String phone
) {
    /** Cắt khoảng trắng thừa; email và số điện thoại bỏ trống được lưu là NULL. */
    public StudentRequest {
        studentCode = trim(studentCode);
        fullName = trim(fullName);
        className = trim(className);
        email = emptyToNull(trim(email));
        phone = emptyToNull(trim(phone));
    }

    private static String trim(String value) {
        return value == null ? null : value.trim();
    }

    private static String emptyToNull(String value) {
        return value == null || value.isEmpty() ? null : value;
    }
}
