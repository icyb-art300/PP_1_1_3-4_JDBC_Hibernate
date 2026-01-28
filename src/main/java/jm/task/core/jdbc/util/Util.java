package jm.task.core.jdbc.util;
import java.sql.*;


public class Util {
    // реализуйте настройку соеденения с БД
    private static final String URL =
            "jdbc:mysql://localhost:3306/mydb?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка подключения к БД", e);
        }
    }

}


//class Main {
//    public static void main(String[] args) {
//        String url = "jdbc:mysql://localhost:3306/mydb?useSSL=false&serverTimezone=UTC";
//        String user = "root";
//        String password = "root";
//
//        try (Connection connection = DriverManager.getConnection(url, user, password)) {
//            System.out.println("Подключение успешно!");
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }
//}