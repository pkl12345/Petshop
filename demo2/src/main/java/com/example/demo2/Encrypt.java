package com.example.demo2;

import org.mindrot.jbcrypt.BCrypt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Encrypt {
    private Connection connect;

    // Constructor để thiết lập kết nối
    public Encrypt() {
        this.connect = DataBase.connectDB();
    }

    public void closeConnection() {
        try {
            if (connect != null) {
                connect.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void registerUser(String username, String password) {
        try {
            // Mã hóa mật khẩu
            String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

            // Lưu tên người dùng và mật khẩu đã mã hóa vào cơ sở dữ liệu
            saveToDatabase(username, hashedPassword);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void saveToDatabase(String username, String hashedPassword) {
        try {
            // Thực hiện lưu vào cơ sở dữ liệu, ví dụ MySQL
            String sql = "UPDATE petshop.admin SET  password = ? WHERE username = ?";
            try (PreparedStatement statement = connect.prepareStatement(sql)) {
                statement.setString(1, hashedPassword);
                statement.setString(2, username);
                statement.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Encrypt encrypt = new Encrypt();
        encrypt.registerUser("admin", "123");
        encrypt.registerUser("admin1","admin123");
        encrypt.closeConnection();
    }
}
//chào tụi bây ahaha!!!

