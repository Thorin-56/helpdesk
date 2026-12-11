package controller;

import dao.CategorieDAO;
import dao.CategorieDAOImpl;
import view.CategorieView;
import view.ConsoleView;

import java.sql.SQLException;

public class CategorieController {
    ConsoleView consoleView = new ConsoleView();
    CategorieView categorieView = new CategorieView(consoleView);
    CategorieDAO categorieDAO = new CategorieDAOImpl();

    public CategorieController() throws SQLException {
    }

    public void affAll(){
        categorieView.displayCategories(categorieDAO.findall());
    }

}
