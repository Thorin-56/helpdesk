import controller.MenuController;

import java.sql.SQLException;

public class Main {

    void main() throws SQLException {
        new MenuController().menuAccueil();
    }
}
