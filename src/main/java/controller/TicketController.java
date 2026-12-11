package controller;

import dao.*;
import model.*;
import view.ConsoleView;
import view.TicketView;

import java.io.Console;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

public class TicketController {
    private TicketDAO ticketDAO = new TicketDAOImpl();
    private CategorieDAO categorieDAO = new CategorieDAOImpl();
    private ConsoleView consoleView = new ConsoleView();
    private TicketView ticketView = new TicketView(consoleView);
    private HistoriqueDAO historiqueDAO = new HistoriqueDAOImpl();

    public TicketController() throws SQLException {
    }

    public void listAllTickets() {
        List<Ticket> tickets = ticketDAO.findall();
        System.out.println(tickets);
        ticketView.displayTickets(tickets);
    }

    public void listAllTicketsByStatut(StatutTicket statut) {
        List<Ticket> tickets = ticketDAO.findByStatus(statut);
        ticketView.displayTickets(tickets);
    }

    public void listAllTicketsByDemandeur(int id) {
        List<Ticket> tickets = ticketDAO.findByDemandeur(id);
        ticketView.displayTickets(tickets);
    }

    public void displayTicketDetail() {
        Ticket ticket = ticketDAO.find(consoleView.questionRetourneEntier("Id du ticket : "));
        List<Historique> historique = historiqueDAO.findByTicket(ticket.getId());
        ticketView.displayTicketDetails(ticket, historique);
    }

    public void closeTicket() {
        Ticket ticket = ticketDAO.find(consoleView.questionRetourneEntier("Id du ticket : "));
        if (ticket.getStatus() == StatutTicket.RESOLU){
            ticket.setStatus(StatutTicket.FERME);
            ticketDAO.update(ticket);
        }
    }

    public void cancelTicket() {
        Ticket ticket = ticketDAO.find(consoleView.questionRetourneEntier("Id du ticket : "));
        if (ticket.getStatus() == StatutTicket.NOUVEAU){
            ticket.setStatus(StatutTicket.ANNULE);
            ticketDAO.update(ticket);
        }
    }

    public void takeTicket(Utilisateur utilisateur) {
        Ticket ticket = ticketDAO.find(consoleView.questionRetourneEntier("Id du ticket : "));
        if (ticket.getStatus() == StatutTicket.NOUVEAU){
            ticket.setTechnicien(utilisateur);
            ticket.setStatus(StatutTicket.EN_COURS);
            ticketDAO.update(ticket);
        }
    }

    public void resoudreTicket() {
        Ticket ticket = ticketDAO.find(consoleView.questionRetourneEntier("Id du ticket : "));
        String solution = consoleView.questionRetourneString("Solution : ");

        if (ticket.getStatus() == StatutTicket.EN_COURS){
            ticket.setStatus(StatutTicket.RESOLU);
            ticket.setSolution(solution);
            ticketDAO.update(ticket);
        }
    }

    public void createTicket(Utilisateur utilisateur) {
        String[] values = ticketView.addTicket();
        String titre = values[0];
        String description = values[1];
        String categorie = values[2];
        String priorite = values[3];

        if (titre.isEmpty() || !Arrays.stream(Priorite.values()).anyMatch((t) -> t.name().equals(priorite)) || categorieDAO.findByLibelle(categorie) == null) {
            System.out.println("erreur");
            System.out.println(titre.isEmpty());
            System.out.println(!Arrays.stream(Priorite.values()).anyMatch((t) -> t.name().equals(priorite)));
            System.out.println(categorieDAO.findByLibelle(categorie) == null);
            return;
        }

        Ticket ticket = new Ticket(titre, description, Priorite.valueOf(priorite), StatutTicket.NOUVEAU, LocalDateTime.now(), utilisateur, categorieDAO.findByLibelle(categorie));
        ticketDAO.add(ticket);
    }

}
