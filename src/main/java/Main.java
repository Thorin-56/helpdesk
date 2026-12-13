import controller.MenuController;
import util.ConnectionFactory;

import java.sql.SQLException;

public class Main {

    void main() throws SQLException {
        new MenuController().menuAccueil();
        ConnectionFactory.fermer();
    }
}
