package controller;

import dao.CategorieDAO;
import dao.CategorieDAOImpl;
import view.CategorieView;

import java.sql.SQLException;

public class CategorieController {
    CategorieView categorieView = new CategorieView();
    CategorieDAO categorieDAO = new CategorieDAOImpl();

    public CategorieController() throws SQLException {
    }

    public void affAll() {
        categorieView.displayCategories(categorieDAO.findall());
    }

}
