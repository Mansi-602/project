package com.edutech.progressive.config;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.IOException;

public class DatabaseConnectionManager {
    private static final String PROPERTIES_FILE = "application.properties";
    private static Properties properties = new Properties();

    static{
            try {
                loadProperties();
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }
    }
        

    public static void loadProperties() throws FileNotFoundException, java.io.IOException{
        try(FileInputStream fis = new FileInputStream(PROPERTIES_FILE)){
            properties.load(fis);
        }catch(IOException e){
            System.err.println("Error loading properties file: "+ e.getMessage());
        }
    }
    public static Connection getConnection() throws SQLException{
        String url = properties.getProperty("spring.datasource.url");
        String password= properties.getProperty("spring.datasource.password");
        String username = properties.getProperty("spring.datasource.username");
        return DriverManager.getConnection(url, username, password);
    }
}
