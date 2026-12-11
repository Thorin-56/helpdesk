package controller;

import dao.UtilisateurDAO;
import dao.UtilisateurDAOImpl;
import model.Utilisateur;
import util.ConsoleFactory;
import view.ConsoleView;

import java.sql.SQLException;

public class ConnexionController {
    private final UtilisateurDAO utilisateurDao = new UtilisateurDAOImpl();
    private final ConsoleView consoleView = ConsoleFactory.getInstance();

    public ConnexionController() throws SQLException {
    }

    public Utilisateur lancer(){

        String email= consoleView.connexion();
        Utilisateur utilisateur = utilisateurDao.findByEmail(email);
        while(utilisateur == null || utilisateur.getActif() == 0){
            if (consoleView.questionRetourneString("[exit] for quit : ").equals("exit")) return null;

            email= consoleView.connexion();
            utilisateur = utilisateurDao.findByEmail(email);
        }

        return utilisateur;
    }
}