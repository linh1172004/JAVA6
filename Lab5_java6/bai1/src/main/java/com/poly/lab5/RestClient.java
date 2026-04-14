package com.poly.lab5;

public class RestClient {

    static String host = "https://fpolyedu.firebaseio.com";

    // GET ALL students
    private static void getAll() {
        var url = host + "/students.json";
        try {
            var connection = HttpClient.openConnection("GET", url);
            var response = HttpClient.readData(connection);
            System.out.println("=== GET ALL ===");
            System.out.println(new String(response));
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    // GET student by key
    private static void getByKey() {
        var url = host + "/students/-OOzExampleKey.json"; // thay <<key>> phù hợp
        try {
            var connection = HttpClient.openConnection("GET", url);
            var response = HttpClient.readData(connection);
            System.out.println("=== GET BY KEY ===");
            System.out.println(new String(response));
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    // POST new student
    private static void post() {
        var url = host + "/students.json";
        var data = "{\"id\": \"SV09\",\"name\": \"Sinh viên 09\",\"mark\": 5.5,\"gender\": true}".getBytes();
        try {
            var connection = HttpClient.openConnection("POST", url);
            var response = HttpClient.writeData(connection, data);
            System.out.println("=== POST ===");
            System.out.println(new String(response));
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    // PUT update student by key
    private static void put() {
        var url = host + "/students/-OOzExampleKey.json"; // thay <<key>> phù hợp
        var data = "{\"id\": \"SV09\",\"name\": \"Sinh viên 09 Updated\",\"mark\": 8.0,\"gender\": true}".getBytes();
        try {
            var connection = HttpClient.openConnection("PUT", url);
            var response = HttpClient.writeData(connection, data);
            System.out.println("=== PUT ===");
            System.out.println(new String(response));
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    // DELETE student by key
    private static void delete() {
        var url = host + "/students/-OOzExampleKey.json"; // thay <<key>> phù hợp
        try {
            var connection = HttpClient.openConnection("DELETE", url);
            HttpClient.readData(connection);
            System.out.println("=== DELETE ===");
            System.out.println("Deleted successfully");
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    public static void main(String[] args) {
        getAll();
        post();
        getByKey();
        put();
        delete();
        getAll();
    }
}
