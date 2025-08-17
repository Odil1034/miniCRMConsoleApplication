package uz.pdp.miniCRM.backend.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public interface DbUtils {

    String url = "jdbc:postgresql://localhost:1034/minicrm";
    String db_username = "postgres";
    String db_password = "1034";
    String driver_url = "org.postgres.Driver";

    static Connection getConnection() throws SQLException {
        DriverManager.registerDriver(DriverManager.getDriver(driver_url));
        return DriverManager.getConnection(url, getProperties());
    }

    static Properties getProperties() {
        Properties properties = new Properties();
        properties.setProperty("username", db_username);
        properties.setProperty("password", db_password);
        return properties;
    }
}
