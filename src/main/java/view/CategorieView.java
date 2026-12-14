package view;

import model.Categorie;
import util.ConsoleFactory;

import java.sql.SQLException;
import java.util.List;

public class CategorieView {
    private final ConsoleView consoleView = ConsoleFactory.getInstance();

    public CategorieView() throws SQLException {
    }

    // Affiche une liste de catégorie
    public void displayCategories(List<Categorie> categories) {
        if (categories.isEmpty()) {
            consoleView.message("Aucune catégorie trouvé", "red");
        } else {
            consoleView.setColor("cyan");
            for (Categorie categorie : categories) {
                System.out.printf("[%03d] - %s\n", categorie.getId(), categorie.getLibelle());
            }
            consoleView.setColor("reset");
        }
    }

    // Affiche une liste de catégorie sur plusdieus colonnes
    public void displayCategorieOptions(List<Categorie> categories) {
        consoleView.setColor("cyan");
        for (Categorie categorie : categories) {
            System.out.printf("[%d] %s | ", categorie.getId(), categorie.getLibelle());
        }
        consoleView.setColor("reset");
        System.out.println();
    }

}
