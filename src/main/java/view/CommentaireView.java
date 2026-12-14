package view;

import model.Commentaire;
import model.Utilisateur;
import util.ConsoleFactory;

import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class CommentaireView {
    private final ConsoleView consoleView = ConsoleFactory.getInstance();

    public CommentaireView() throws SQLException {
    }

    // Affiche Les commentaire
    public void displayTicketCommentaire(Utilisateur utilisateur, List<Commentaire> commentaires) {

        consoleView.setColor("cyan");
        for (Commentaire commentaire : commentaires) {
            consoleView.accueilMessage(utilisateur, commentaire.getAuteur().getIdentity() + " le " + commentaire.getDateCommentaire().format(DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm:ss")), false);
            System.out.println(commentaire.getText());
            System.out.println();
        }
        consoleView.setColor("reset");

    }
}
