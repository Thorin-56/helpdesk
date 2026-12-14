package view;

import model.Utilisateur;
import util.ConsoleFactory;

import java.sql.SQLException;

public class MenuView {
    private final ConsoleView consoleView = ConsoleFactory.getInstance();


    public MenuView() throws SQLException {
    }

    // Affiche un menu et retourne le choix
    public int menu(Utilisateur utilisateur, String menuTitre, String[] options) {
        consoleView.accueilMessage(utilisateur, menuTitre, true);
        // Affiche les options
        for (int i = 1; i <= options.length; i++) {
            System.out.println(i + ". " + options[i - 1]);
        }
        System.out.println("0. Quitter");
        // Demande le choix
        Integer choix = consoleView.questionRetourneEntier("Choix : ");
        if (choix == null) choix = -1;
        return choix;
    }
}
