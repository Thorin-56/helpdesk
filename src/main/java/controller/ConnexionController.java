package controller;

import dao.UtilisateurDAO;
import dao.UtilisateurDAOImpl;
import model.Utilisateur;
import view.ConsoleView;

import java.sql.SQLException;
import java.util.Scanner;

public class ConnexionController {
    private ConsoleView view = new ConsoleView();
    private UtilisateurDAO utilisateurDao = new UtilisateurDAOImpl();

    public ConnexionController() throws SQLException {
    }

    public Utilisateur lancer(){
        Utilisateur utilisateur =null;

        while(utilisateur == null){
            String email= view.connexion();
            utilisateur = utilisateurDao.findByEmail(email);
        }

        return utilisateur;
    }
}