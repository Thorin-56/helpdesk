import controller.ConnexionController;
import controller.MenuController;
import model.Utilisateur;

import java.sql.SQLException;

public class Main {

    void main() throws SQLException {

        boolean exit = false;

        while (!exit) {
            ConnexionController connexionController = new ConnexionController();
            MenuController menuController = new MenuController();

            Utilisateur utilisateur = connexionController.lancer();
            if (utilisateur == null) {
                exit = true;
            } else {
                menuController.menu(utilisateur);
            }
        }
    }
}
