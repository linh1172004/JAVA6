package com.poly.lab5.bai3;

import com.poly.lab5.bai3.entity.Student;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Database {

    // Chứa danh sách sinh viên
    public static Map<String, Student> map = new HashMap<>();

    // Bổ sung dữ liệu mẫu vào map
    static {
        map.put(getKey(), new Student("SV01", "Lý Thái Tổ", true, 9.5));
        map.put(getKey(), new Student("SV02", "Lê Trọng Tấn", true, 4.5));
        map.put(getKey(), new Student("SV03", "Nguyễn Thị Minh Khai", false, 8.5));
        map.put(getKey(), new Student("SV04", "Đoàn Trung Trực", true, 6.0));
    }

    // Lấy key ngẫu nhiên
    public static String getKey() {
        return Integer.toHexString(UUID.randomUUID().toString().hashCode());
    }
}
