package cl.encargoexamendoo.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectDB {
    private static final String URL = "jdbc:mysql://localhost:3306/patitas_felices";
    private static final String USERNAME = "root";
    private static final String PASS = "admin123";

    private ConnectDB(){}

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL,USERNAME,PASS);
    }
}
