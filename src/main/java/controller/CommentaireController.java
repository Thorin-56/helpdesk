package controller;

import dao.CommentaireDAO;
import dao.CommentaireDAOImpl;
import model.*;
import util.ConsoleFactory;
import view.CommentaireView;
import view.ConsoleView;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class CommentaireController {
    private final CommentaireDAO commentaireDAO = new CommentaireDAOImpl();
    private final ConsoleView consoleView = ConsoleFactory.getInstance();
    private final CommentaireView commentaireView = new CommentaireView();

    public CommentaireController() throws SQLException {
    }

    public void displayTicketCommentaire(Utilisateur utilisateur, Ticket ticket){
        consoleView.setColor("blue");
        consoleView.accueilMessage(utilisateur, "Commentaires", false);
        consoleView.setColor("reset");
        List<Commentaire> commentaires = commentaireDAO.findByTicket(ticket.getId());
        if (commentaires.isEmpty()){
            consoleView.message("Il n'y a aucun commentaire sur ce ticket", "blue");
            return;
        }
        commentaireView.displayTicketCommentaire(utilisateur, commentaires);

    }

    public void ajouterCommentaire(Utilisateur utilisateur, Ticket ticket){
        if (ticket.getStatut() != StatutTicket.EN_COURS && ticket.getStatut() != StatutTicket.RESOLU){
            consoleView.message("Le ticket est " + ticket.getStatut(), "red");
            return;
        }
        if (utilisateur.getRole() == Role.TECHNICIEN && ticket.getTechnicien().getId() != utilisateur.getId()){
            consoleView.message("Vous n'êtes pas le technicien associé a ce ticket ", "red");
            return;
        }

        String text = consoleView.questionRetourneString("Commentaire : \n", 20, 300);
        if (text.isEmpty()){
            consoleView.message("Commentaire annulé", "blue");
            return;
        }

        commentaireDAO.add(new Commentaire(ticket, utilisateur, text, LocalDateTime.now()));
        consoleView.message("Commentaire ajouté avec succès", "green");
    }

}
