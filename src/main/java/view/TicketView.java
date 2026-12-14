package view;

import model.Historique;
import model.Ticket;
import model.Utilisateur;
import util.ConsoleFactory;

import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class TicketView {
    private final ConsoleView consoleView;

    public TicketView() throws SQLException {
        this.consoleView = ConsoleFactory.getInstance();
    }
    // Demande les champs pour l'ajout d'un ticket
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

    // Affiche une liste de tickets
    public void displayTickets(List<Ticket> tickets) {
        if (tickets.isEmpty()) {
            consoleView.message("Aucun tickets trouvé", "red");
        } else {
            consoleView.setColor("cyan");
            for (Ticket ticket : tickets) {
                System.out.printf("[%03d] - %-40s [%-8s]\n", ticket.getId(), ticket.getTitre(), ticket.getStatut());
            }
            consoleView.setColor("reset");
        }
    }

    // Affiche les détail d'un ticket
    public void displayTicketDetails(Utilisateur utilisateur, Ticket ticket, List<Historique> historiques) {
        consoleView.setColor("cyan");
        System.out.printf(
                """
                        ID            : %03d%-27s | Création    : %s
                        Titre         : %-30s | Description : %s
                        Demandeur     : %-30s | Technicien  : %s
                        Status        : %-30s | Catégorie   : %s
                        Résolution    : %-30s | Solution    : %s
                        """,
                ticket.getId(), "", ticket.getDateCreation().format(DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm:ss")),
                ticket.getTitre(), ticket.getDescription(),
                ticket.getDemandeur().getEmail(), ticket.getTechnicien() == null ? "/" : ticket.getTechnicien().getEmail(),
                ticket.getCategorie().getLibelle(), ticket.getStatut(),
                ticket.getDateResolution() == null ? "/" : ticket.getDateResolution().format(DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm:ss")), ticket.getSolution() == null ? "/" : ticket.getSolution());
        consoleView.setColor("blue");
        consoleView.accueilMessage(utilisateur, "Historique", false);
        consoleView.setColor("cyan");
        for (Historique historique : historiques) {
            System.out.printf("%-8s => %-8s  [%s]\n", historique.getAncienStatut(), historique.getNouveauStatut(), historique.getDateAction().format(DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm:ss")));
        }
        consoleView.setColor("reset");
    }

    // affiche les tickets sur plusieurs colonnes
    public void displayTicketsOptions(List<Ticket> tickets) {
        consoleView.setColor("cyan");
        int lenght = 0;
        for (Ticket ticket : tickets) {
            if (lenght > 150){
                System.out.println();
                lenght = 0;
            }
            System.out.printf("[%03d] %-50s  ", ticket.getId(), ticket.getTitre());
            lenght += Math.max(ticket.getTitre().length(), 64) + 8;
        }
        consoleView.setColor("reset");
        System.out.println();
    }
}
