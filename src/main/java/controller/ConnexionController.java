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

    public Utilisateur lancer() {

        String email;
        Utilisateur utilisateur = null;

        // Deamnder l'email
        while (utilisateur == null || utilisateur.getActif() == 0) {
            email = consoleView.connexion();
            utilisateur = utilisateurDao.findByEmail(email);

            if (utilisateur != null && utilisateur.getActif() == 0) {
                consoleView.message("Ce compte est inactif", "yellow");
            }
            if (email.isEmpty() || email.equalsIgnoreCase("exit")) {
                String exit = consoleView.questionRetourneString("Quitter (y/n)[y] : ");
                if (exit.equalsIgnoreCase("y") || exit.isEmpty()) return null;
            } else if (utilisateur == null) {
                consoleView.message("Cet email n'existe pas", "yellow");
            }
        }


        boolean password_verify = false;

        // Deamnder le mot de passe
        while (!password_verify) {
            String password = consoleView.questionRetourneString("Votre mot de passe : ");

            if (password.isEmpty()) {
                String exit = consoleView.questionRetourneString("Quitter (y/n)[y] : ");
                if (exit.equalsIgnoreCase("y") || exit.isEmpty()) return null;
            }
            password_verify = utilisateur.verifyPassword(password);
            if (!password_verify) {
                consoleView.message("Mot de passe incorrecte", "yellow");
            }
        }

        consoleView.message("Vous êtes connecté", "green");
        return utilisateur;
    }
}