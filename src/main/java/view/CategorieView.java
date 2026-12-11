package view;

import model.Categorie;
import util.ConsoleFactory;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class CategorieView {
    private final ConsoleView consoleView;

    public CategorieView() throws SQLException {
        this.consoleView = ConsoleFactory.getInstance();
    }

    public void displayCategories(List<Categorie> categories) {
        System.out.println("Catégories existantes : \n");
        for (Categorie categorie : categories) {
            System.out.println("[" + categorie.getId() + "] - " + categorie.getLibelle());
        }
    }

    public String addCategories() {
        return consoleView.questionRetourneString("Nom de la catégorie (enter pour annuler): ");
    }

    public String removeCategories() {
        return consoleView.questionRetourneString("Nom de la catégorie a supprimer (enter pour annuler): ");
    }
}
