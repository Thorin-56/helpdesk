package view;

import model.Utilisateur;
import util.ConsoleFactory;

import java.sql.SQLException;

public class UtilisateurView {
    private final ConsoleView consoleView = ConsoleFactory.getInstance();

    public UtilisateurView() throws SQLException {
    }

    // Affiche le profil utilisateur
    public void displayProfil(Utilisateur utilisateur){
        consoleView.setColor("cyan");
        System.out.printf(
                """
                NOM    : %s
                PRENOM : %s
                EMAIL  : %s
                ROLE   : %s
                """,
                utilisateur.getNom(),
                utilisateur.getPrenom(),
                utilisateur.getEmail(),
                utilisateur.getRole());
        consoleView.setColor("reset");
    }
}
