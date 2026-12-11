package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    private static final String URL= "jdbc:mysql://172.16.120.71:3306/helpdesk";
    private static final String USER="root";
    private static final String PASSWORD="";
    private static Connection instance;

    public static synchronized Connection getInstance() throws SQLException {
        if(instance==null || instance.isClosed()){
            instance=DriverManager.getConnection(URL,USER,PASSWORD);
        }
        return instance;
    }

    public static synchronized void fermer(){
        if(instance !=null){
            try {
                instance.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}