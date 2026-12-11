import controller.ConnexionController;
import controller.MenuDemandeurController;
import controller.MenuTechnicienController;
import model.Role;
import model.Utilisateur;

import java.sql.SQLException;

public class Main {
    static void main() throws SQLException {

        boolean exit = false;

        while (!exit) {
            ConnexionController connexionController = new ConnexionController();
            MenuDemandeurController menuDemandeurController = new MenuDemandeurController();
            MenuTechnicienController menuTechnicienController = new MenuTechnicienController();

            Utilisateur utilisateur = connexionController.lancer();
            if (utilisateur == null){
                exit = true;
            } else if (utilisateur.getRole() == Role.DEMANDEUR) {
                menuDemandeurController.menu(utilisateur);
            } else if (utilisateur.getRole() == Role.TECHNICIEN) {
                menuTechnicienController.menu(utilisateur);
            }
        }
    }
}
