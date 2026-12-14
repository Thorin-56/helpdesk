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

    // Afficher toutes les catégories
    public void displayAll() {
        categorieView.displayCategories(categorieDAO.findAll());
    }

    // Demande l'id d'une catégorie et retourne celle associé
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

    // Procédure pour créer une catégorie
    public void addCategorie() {
        // Demande le Libelle
        String libelle = consoleView.questionRetourneString("Nom de la catégorie [enter pour annuler] : ", 5);
        if (libelle.isEmpty()) {
            consoleView.message("Ajout annulé", "blue");
            return;
        }

        // Crée la Catégorie
        categorieDAO.add(new Categorie(libelle));
        consoleView.message("Catégorie crée avec succès", "green");

    }

    // Procédure pour renommer une catégorie
    public void renameCategorie() {
        // Affiche les catégores existante
        categorieView.displayCategorieOptions(categorieDAO.findAll());

        // Demande la catégorie a renommer
        Categorie categorie = getCategorie();
        if (categorie == null) {
            consoleView.message("Renommage annulé", "blue");
            return;
        }

        // Demande le libelle
        String libelle = consoleView.questionRetourneString("Nom de la catégorie [enter pour annuler] : ", 5);
        if (libelle.isEmpty()) {
            consoleView.message("Suppression annulé", "blue");
            return;
        }

        // Renomme la catégorie
        categorie.setLibelle(libelle);
        categorieDAO.update(categorie);
        consoleView.message("Catégorie renommé avec succès", "green");
    }
}
