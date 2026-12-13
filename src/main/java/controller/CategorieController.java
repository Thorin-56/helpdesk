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
        categorieView.displayCategories(categorieDAO.findAll());
    }

    public Categorie getCategorie() {
        Integer id = consoleView.questionRetourneEntier("Id de la catégorie [enter pour annuler] : ");
        if (id == null) return null;
        Categorie categorie = categorieDAO.find(id);
        if (categorie == null) {
            consoleView.message("Catégorie Invalide", "red");
            return null;
        }
        return categorie;
    }

    public void addCategorie() {
        String libelle = "";
        while (libelle.length() < 3) {
            libelle = consoleView.questionRetourneString("Nom de la catégorie [enter pour annuler] : ");
            if (libelle.isEmpty()) {
                consoleView.message("Ajout annulé", "blue");
                return;
            }
            if (libelle.length() < 3) {
                consoleView.message("Le nom doit fair au moins 3 charactères", "yellow");
            }
        }
        categorieDAO.add(new Categorie(libelle));
        consoleView.message("Catégorie crée avec succès", "green");

    }

    public void renameCategorie() {
        categorieView.displayCategorieOptions(categorieDAO.findAll());
        Categorie categorie = getCategorie();
        if (categorie == null) {
            consoleView.message("Renommage annulé", "blue");
            return;
        }

        String libelle = "";
        while (libelle.length() < 3) {
            libelle = consoleView.questionRetourneString("Nom de la catégorie [enter pour annuler] : ");
            if (libelle.isEmpty()) {
                consoleView.message("Suppression annulé", "blue");
                return;
            }
            if (libelle.length() < 3) {
                consoleView.message("Le nom doit fair au moins 3 charactères", "yellow");
            }
        }
        categorie.setLibelle(libelle);
        categorieDAO.update(categorie);
        consoleView.message("Catégorie renommé avec succès", "green");
    }
}
