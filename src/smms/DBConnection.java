package smms;

import java.sql.*;

public class DBConnection {

    private static DBConnection dBConnection;
    private Connection connection;

    private DBConnection() throws ClassNotFoundException, SQLException {

        Class.forName("com.mysql.cj.jdbc.Driver");

        String password = System.getenv("SMMS_DB_PASSWORD");

        if (password == null) {
            throw new SQLException("Database password is missing");
        }

        connection = DriverManager.getConnection(
                "jdbc:mysql://localhost/StudentDB",
                "root",
                password
        );

        System.out.println("Database connected successfully!");
    }

    public static DBConnection getInstance()
            throws ClassNotFoundException, SQLException {

        if (dBConnection == null) {
            dBConnection = new DBConnection();
        }

        return dBConnection;
    }

    public Connection getConnection() {
        return connection;
    }
}