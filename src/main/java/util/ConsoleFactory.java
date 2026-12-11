package util;

import view.ConsoleView;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class ConsoleFactory {
    private static Scanner scanner = new Scanner(System.in);
    private static ConsoleView instance;

    public static synchronized ConsoleView getInstance() throws SQLException {
        if(instance==null){
            instance= new ConsoleView(scanner);
        }
        return instance;
    }
}