package util;
import java.sql.*; import java.util.*;
public class DBUtil {
    public static Connection getConnection() throws Exception {
        Properties prop=new Properties();
        prop.load(DBUtil.class.getClassLoader().getResourceAsStream("db.properties"));
        Class.forName(prop.getProperty("driver"));
        return DriverManager.getConnection(prop.getProperty("url"), prop.getProperty("username"), prop.getProperty("password"));
    }
}
