package view;


import util.ConsoleFactory;

import java.sql.SQLException;

public class TableauDeBordView {
    private ConsoleView consoleView;

    public TableauDeBordView() throws SQLException {
        this.consoleView = ConsoleFactory.getInstance();
    }

}
