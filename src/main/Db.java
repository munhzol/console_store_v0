package main;

import java.sql.*;

public class Db {
    private String url = "jdbc:mysql://localhost:3306/";
    private String user = "root";
    private String password = "Aa@123123";

    private Connection conn;
    private Statement stmt;
    private ResultSet rs;

    public Db(String dbName) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            this.conn = DriverManager.getConnection(url + dbName, user, password);

            this.stmt = this.conn.createStatement();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ResultSet query(String sql) throws Exception {
        this.rs = this.stmt.executeQuery(sql);
        return this.rs;
    }

    public int createSQLTEST() throws SQLException {
        System.out.println("Creating SQL Test Table...");
        try {
        System.out.println("Creating SQL Test Table...");
            this.stmt.executeUpdate(
                    "Create TABLE IF NOT EXISTS students (id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(50), age INT)");
            return 1;
        } catch (SQLException e) {
            System.err.println("❌ SQL Error: " + e.getMessage());
            e.printStackTrace(); // this shows full error details
            return 0;
        }
    }

    public int execute(String sql) {
        try {
            int rowsAffected;
            rowsAffected = this.stmt.executeUpdate(sql);
            return rowsAffected;
        } catch (Exception e) {
            System.out.println("Error executing update: " + e.getMessage());
            // e.printStackTrace();
            return 0;
        }
    }

    public void close() {
        try {
            if (this.rs != null)
                this.rs.close();
            if (this.stmt != null)
                this.stmt.close();
            if (this.conn != null)
                this.conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
