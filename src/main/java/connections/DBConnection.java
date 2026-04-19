package main.java.connections;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {
    private static Properties props = new Properties();
    private static Connection conn;

    public static Connection connection() throws IOException, SQLException{
        
        props.load(new FileInputStream(".properties"));
            
        conn = DriverManager.getConnection(
            props.getProperty("db.url"),
            props.getProperty("db.user"),
            props.getProperty("db.password")
        );
        
        return conn;
    }
}