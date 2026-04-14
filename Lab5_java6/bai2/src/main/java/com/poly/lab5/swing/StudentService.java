package com.poly.lab5.swing;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class StudentService {

    private static final String HOST = "https://fpolyedu.firebaseio.com";
    private static final ObjectMapper mapper = new ObjectMapper();

    // GET ALL - trả về list [key, student]
    public static List<Map.Entry<String, Student>> getAll() {
        var url = HOST + "/students.json";
        try {
            var connection = HttpClient.openConnection("GET", url);
            var response = HttpClient.readData(connection);
            var studentMap = mapper.readValue(response, StudentMap.class);
            if (studentMap == null) return new ArrayList<>();
            return new ArrayList<>(studentMap.entrySet());
        } catch (Exception ex) {
            ex.printStackTrace();
            return new ArrayList<>();
        }
    }

    // GET BY KEY
    public static Student getByKey(String key) {
        var url = HOST + "/students/" + key + ".json";
        try {
            var connection = HttpClient.openConnection("GET", url);
            var response = HttpClient.readData(connection);
            return mapper.readValue(response, Student.class);
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    // POST - tạo mới, trả về key
    public static String post(Student student) {
        var url = HOST + "/students.json";
        try {
            var data = mapper.writeValueAsBytes(student);
            var connection = HttpClient.openConnection("POST", url);
            var response = HttpClient.writeData(connection, data);
            // response: {"name": "key"}
            var result = mapper.readValue(response, Map.class);
            return (String) result.get("name");
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    // PUT - cập nhật
    public static Student put(String key, Student student) {
        var url = HOST + "/students/" + key + ".json";
        try {
            var data = mapper.writeValueAsBytes(student);
            var connection = HttpClient.openConnection("PUT", url);
            var response = HttpClient.writeData(connection, data);
            return mapper.readValue(response, Student.class);
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    // DELETE
    public static void delete(String key) {
        var url = HOST + "/students/" + key + ".json";
        try {
            var connection = HttpClient.openConnection("DELETE", url);
            connection.setDoOutput(false);
            connection.connect();
            connection.disconnect();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
