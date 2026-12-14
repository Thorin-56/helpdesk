package util;

import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    private static final Dotenv env = Dotenv.load();
    private static final String URL= "jdbc:mysql://"+env.get("DB_HOST")+":"+env.get("DB_PORT")+"/"+env.get("DB_DATABASE");
    private static final String USER=env.get("DB_USER");
    private static final String PASSWORD=env.get("DB_PASSWORD");
    private static Connection instance;

    // retourne la connection sql
    public static synchronized Connection getInstance() throws SQLException {
        if(instance==null || instance.isClosed()){
            instance=DriverManager.getConnection(URL,USER,PASSWORD);
        }
        return instance;
    }

    // ferme la connection sql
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