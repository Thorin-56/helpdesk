package view;

import model.Historique;
import model.Ticket;

import java.util.List;

public class TicketView {
    private ConsoleView consoleView;

    public TicketView(ConsoleView consoleView) {
        this.consoleView = consoleView;
    }

    public String[] addTicket() {
        String titre = consoleView.questionRetourneString("Titre du ticket : ");
        String description = consoleView.questionRetourneString("Description du ticket : ");
        String categorie = consoleView.questionRetourneString("Catégorie du ticket : ");
        String priorite = consoleView.questionRetourneString("Priorité du ticket [BASSE/NORMALE/HAUTE] : ");
        String[] result = {titre, description, categorie, priorite};
        return result;
    }

    public void displayTickets(List<Ticket> tickets) {
        System.out.println("Tickets existantes : \n");
        for (Ticket ticket : tickets) {
            System.out.printf("Ticket[%s] : %s\n", ticket.getId(), ticket.getTitre());
        }
    }

    public void displayTicketDetails(Ticket ticket, List<Historique> historiques) {
        System.out.printf(
                "Ticket[%s] : %s \n" +
                "Description : \n" +
                "%s \n" +
                "Demandeur : %s | Technicien : %s \n" +
                "Catégorie : %s | Status : %s \n" +
                "Solution : \n" +
                "%s \n", ticket.getId(), ticket.getTitre(), ticket.getDescription(), ticket.getDemandeur().getEmail(), ticket.getTechnicien() == null ? "/" : ticket.getTechnicien().getEmail(), ticket.getCategorie(), ticket.getStatus(), ticket.getSolution());
        System.out.println("Historique : ");
        for (Historique historique : historiques){
            System.out.printf("%s => %s  [%s]\n", historique.getAncien_statut(), historique.getNouveau_statut(), historique.getDate_action());
        }
    }
}
