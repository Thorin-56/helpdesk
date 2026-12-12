package controller;

import dao.CategorieDAO;
import dao.CategorieDAOImpl;
import model.Categorie;
import util.ConsoleFactory;
import view.CategorieView;
import view.ConsoleView;

import java.sql.SQLException;

public class CategorieController {
    CategorieView categorieView = new CategorieView();
    CategorieDAO categorieDAO = new CategorieDAOImpl();
    private final ConsoleView consoleView = ConsoleFactory.getInstance();

    public CategorieController() throws SQLException {
    }

    public void displayAll() {
        categorieView.displayCategories(categorieDAO.findall());
    }

    public void addCategorie() {
        String libelle = "";
        while (libelle.length() < 3) {
            libelle = categorieView.addCategories();
            if (libelle.isEmpty()) {
                consoleView.message("Ajout annulé");
                return;
            }
            if (libelle.length() < 3) {
                consoleView.message("Le nom doit fair au moins 3 charactères");
            }
        }
        categorieDAO.add(new Categorie(libelle));

    }

    public void renameCategorie() {
        Categorie categorie = null;
        while (categorie == null) {
            categorie = categorieDAO.find(categorieView.removeCategories());
            if (categorie == null) {
                displayAll();
            }
        }

        String libelle = "";
        while (libelle.length() < 3) {
            libelle = consoleView.questionRetourneString("Nom de la catégorie : ");
            if (libelle.isEmpty()) {
                consoleView.message("Suppression annulé");
                return;
            }
            if (libelle.length() < 3) {
                consoleView.message("Le nom doit fair au moins 3 charactères");
            }
        }
        categorie.setLibelle(libelle);
        categorieDAO.update(categorie);
    }
}
