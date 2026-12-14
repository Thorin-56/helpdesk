package util;

import view.ConsoleView;

import java.sql.SQLException;
import java.util.Scanner;

public class ConsoleFactory {
    private static final Scanner scanner = new Scanner(System.in);
    private static ConsoleView instance;

    // retourne la ConsolView
    public static synchronized ConsoleView getInstance() throws SQLException {
        if (instance == null) {
            instance = new ConsoleView(scanner);
        }
        return instance;
    }
}