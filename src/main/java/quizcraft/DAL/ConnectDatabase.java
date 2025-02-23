/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.DAL;

/**
 *
 * @author hp
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ConnectDatabase {

    private Connection conn;
    private static Statement s;
    private String url;
    private String dbName;
    private String driver;
    private String userName;
    private String password;

    public ConnectDatabase() {
        url = "jdbc:mysql://localhost:3306/";
        dbName = "tracnghiem";
        driver = "com.mysql.cj.jdbc.Driver";
        userName = "root";
        password = "Oanh2004!";

    }

    public void connect() throws SQLException {
        try {

            Class.forName(driver);
            conn = DriverManager.getConnection(url + dbName + "?allowPublicKeyRetrieval=true&sslMode=DISABLED", userName, password);
        } catch (ClassNotFoundException e) {
            System.out.println("Lỗi kết nối thất bại");
            throw new SQLException("Driver not found");
        }

    }

    public void disconnect() {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public ResultSet executeQuery(String sql) {//executeQuery() được sử dụng để thực thi các câu lệnh SELECT trả về dữ liệu trong ResultSet
        ResultSet rs = null;
        try {
            Statement statement = conn.createStatement();
            rs = statement.executeQuery(sql);

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return rs;
    }

    public void executeUpdate(String sql) {//executeUpdate() trong JDBC được sử dụng để thực thi các câu lệnh SQL như INSERT, UPDATE, DELETE hoặc các câu lệnh khác như CREATE TABLE, ALTER TABLE và DROP TABLE
        //connect();
        System.out.println("bat dau execute");
        try {
            Statement statement = conn.createStatement();
            statement.executeUpdate(sql);
            System.out.println("ket thuc execute");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
    
    public Connection getConnection() {
        return conn;
    }


    //test connection
    public static void main(String[] args) throws SQLException {
        ConnectDatabase c = new ConnectDatabase();
        c.connect();
    }
}
