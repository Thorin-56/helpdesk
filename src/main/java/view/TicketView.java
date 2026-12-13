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
        consoleView.message("[Laissez tout vide pour annuler]");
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
        if (tickets.isEmpty()) {
            consoleView.message("Aucun tickets trouvé", "red");
        } else {
            consoleView.setColor("cyan");
            for (Ticket ticket : tickets) {
                System.out.printf("[%s] - %s [%s]\n", ticket.getId(), ticket.getTitre(), ticket.getStatut());
            }
            consoleView.setColor("reset");
        }
    }

    public void displayTicketDetails(Ticket ticket, List<Historique> historiques) {
        consoleView.setColor("cyan");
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
        consoleView.setColor("reset");
    }

    public void displayTicketsOptions(List<Ticket> tickets) {
        consoleView.setColor("cyan");
        int lenght = 0;
        String text;
        for (Ticket ticket : tickets) {
            if (lenght > 150){
                System.out.println();
                lenght = 0;
            }
            text = "["+ticket.getId()+"] "+ticket.getTitre()+" | ";
            System.out.print(text);
            lenght += text.length();
        }
        consoleView.setColor("reset");
        System.out.println();
    }
}
