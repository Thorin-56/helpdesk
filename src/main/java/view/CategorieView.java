package view;

import model.Categorie;
import util.ConsoleFactory;

import java.sql.SQLException;
import java.util.List;

public class CategorieView {
    private final ConsoleView consoleView;

    public CategorieView() throws SQLException {
        this.consoleView = ConsoleFactory.getInstance();
    }

    public void displayCategories(List<Categorie> categories) {
        for (Categorie categorie : categories) {
            System.out.println("[" + categorie.getId() + "] - " + categorie.getLibelle());
        }
    }

    public String addCategories() {
        return consoleView.questionRetourneString("Nom de la catégorie [enter pour annuler] : ");
    }

    public int removeCategories() {
        return consoleView.questionRetourneEntier("ID de la catégorie [enter pour annuler] : ");
    }
}
