package view;

import model.Historique;
import model.Ticket;
import util.ConsoleFactory;

import java.sql.SQLException;
import java.util.List;

public class TicketView {
    private final ConsoleView consoleView;

    public TicketView() throws SQLException {
        this.consoleView = ConsoleFactory.getInstance();
    }

    public String[] addTicket(String titre, String description, String categorie, String priorite) {
        String new_titre = consoleView.questionRetourneString("Titre du ticket [" + titre + "]: ");
        String new_description = consoleView.questionRetourneString("Description du ticket [" + description + "]: ");
        String new_categorie = consoleView.questionRetourneString("Catégorie du ticket [" + categorie + "]: ");
        String new_priorite = consoleView.questionRetourneString("Priorité du ticket [BASSE/NORMALE/HAUTE] [" + priorite + "]: ");

        titre = new_titre.isEmpty() ? titre : new_titre;
        description = new_description.isEmpty() ? description : new_description;
        categorie = new_categorie.isEmpty() ? categorie : new_categorie;
        priorite = new_priorite.isEmpty() ? priorite : new_priorite;

        return new String[]{titre, description, categorie, priorite};
    }

    public void displayTickets(List<Ticket> tickets) {
        for (Ticket ticket : tickets) {
            System.out.printf("[%s] - %s [%s]\n", ticket.getId(), ticket.getTitre(), ticket.getStatut());
        }
    }

    public void displayTicketDetails(Ticket ticket, List<Historique> historiques) {
        System.out.printf(
                """
                        Ticket[%s] : %s\s
                        Description : %s\s
                        Demandeur : %s | Technicien : %s\s
                        Catégorie : %s | Status : %s\s
                        Solution : %s\s
                        """,
                ticket.getId(), ticket.getTitre(),
                ticket.getDescription(),
                ticket.getDemandeur().getEmail(), ticket.getTechnicien() == null ? "/" : ticket.getTechnicien().getEmail(),
                ticket.getCategorie().getLibelle(), ticket.getStatut(),
                ticket.getSolution());
        System.out.println("Historique : ");
        for (Historique historique : historiques) {
            System.out.printf("%s => %s  [%s]\n", historique.getAncien_statut(), historique.getNouveau_statut(), historique.getDate_action());
        }
    }
}
