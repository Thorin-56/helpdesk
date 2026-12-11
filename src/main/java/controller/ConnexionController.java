package controller;

import dao.UtilisateurDAO;
import dao.UtilisateurDAOImpl;
import model.Utilisateur;
import view.ConsoleView;

import java.sql.SQLException;
import java.util.Scanner;

public class ConnexionController {
    private Scanner scan = new Scanner(System.in);
    private ConsoleView view = new ConsoleView(scan);
    private UtilisateurDAO utilisateurDao = new UtilisateurDAOImpl();

    public ConnexionController() throws SQLException {
    }

    public void lancer(){
        Utilisateur utilisateur =null;

        while(utilisateur == null){
            String email= view.connexion();
            utilisateur = utilisateurDao.findByEmail(email);
        }
    }

}