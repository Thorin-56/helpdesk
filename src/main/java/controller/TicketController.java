package controller;

import dao.*;
import model.*;
import util.ConsoleFactory;
import view.ConsoleView;
import view.TicketView;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class TicketController {
    private final TicketDAO ticketDAO = new TicketDAOImpl();
    private final CategorieDAO categorieDAO = new CategorieDAOImpl();
    private final HistoriqueDAO historiqueDAO = new HistoriqueDAOImpl();

    private final CategorieController categorieController = new CategorieController();

    private final TicketView ticketView = new TicketView();
    private final ConsoleView consoleView = ConsoleFactory.getInstance();

    public TicketController() throws SQLException {
    }

    public Ticket getTicket(Utilisateur utilisateur) {
        Integer id = consoleView.questionRetourneEntier("Id du ticket : ");
        if (id == null) return null;
        Ticket ticket = ticketDAO.find(id);
        if (ticket == null) {
            consoleView.message("Ticket Invalide");
            return null;
        }
        if (utilisateur.getRole() == Role.DEMANDEUR && ticket.getDemandeur().getId() != utilisateur.getId()) {
            consoleView.message("Accès refusé");
            return null;
        }
        return ticket;
    }

    public void listAllTickets() {
        List<Ticket> tickets = ticketDAO.findAll();
        ticketView.displayTickets(tickets);
    }

    public void listAllTicketsByStatut(StatutTicket statut) {
        List<Ticket> tickets = ticketDAO.findByStatut(statut);
        ticketView.displayTickets(tickets);
    }

    public void listAllTicketsByDemandeur(int id) {
        List<Ticket> tickets = ticketDAO.findByDemandeur(id);
        ticketView.displayTickets(tickets);
    }

    public void displayTicketDetail(Utilisateur utilisateur) {
        Ticket ticket = getTicket(utilisateur);
        if (ticket == null) return;
        List<Historique> historique = historiqueDAO.findByTicket(ticket.getId());
        ticketView.displayTicketDetails(ticket, historique);
    }

    public void closeTicket(Utilisateur utilisateur) {
        Ticket ticket = getTicket(utilisateur);
        if (ticket == null) return;

        if (ticket.getStatut() == StatutTicket.RESOLU) {
            ticket.setStatus(StatutTicket.FERME);
            ticketDAO.update(ticket);
            Historique historique = new Historique(StatutTicket.RESOLU, StatutTicket.FERME, LocalDateTime.now(), utilisateur, ticket);
            historiqueDAO.add(historique);
        } else {
            consoleView.message("Le ticket doit être : RESOLU");
        }
    }

    public void refuserTicketResolu(Utilisateur utilisateur) {
        Ticket ticket = getTicket(utilisateur);
        if (ticket == null) return;

        if (ticket.getStatut() == StatutTicket.RESOLU) {
            ticket.setStatus(StatutTicket.EN_COURS);
            ticket.setDate_resolution(null);
            ticket.setSolution(null);
            ticketDAO.update(ticket);
            Historique historique = new Historique(StatutTicket.RESOLU, StatutTicket.EN_COURS, LocalDateTime.now(), utilisateur, ticket);
            historiqueDAO.add(historique);
        } else {
            consoleView.message("Le ticket doit être : RESOLU");
        }
    }

    public void cancelTicket(Utilisateur utilisateur) {
        Ticket ticket = getTicket(utilisateur);
        if (ticket == null) return;
        if (ticket.getStatut() == StatutTicket.NOUVEAU) {
            ticket.setStatus(StatutTicket.ANNULE);
            ticketDAO.update(ticket);
            Historique historique = new Historique(StatutTicket.NOUVEAU, StatutTicket.ANNULE, LocalDateTime.now(), utilisateur, ticket);
            historiqueDAO.add(historique);
        } else {
            consoleView.message("Le ticket doit être : NOUVEAU");
        }
    }

    public void takeTicket(Utilisateur utilisateur) {
        Ticket ticket = getTicket(utilisateur);
        if (ticket == null) return;
        if (ticket.getTechnicien() != null) {
            consoleView.message("Le ticket a déjà était pris par " + ticket.getTechnicien().getIdentity());
            return;
        }
        if (ticket.getStatut() == StatutTicket.NOUVEAU) {
            ticket.setTechnicien(utilisateur);
            ticket.setStatus(StatutTicket.EN_COURS);
            ticketDAO.update(ticket);
            Historique historique = new Historique(StatutTicket.NOUVEAU, StatutTicket.EN_COURS, LocalDateTime.now(), utilisateur, ticket);
            historiqueDAO.add(historique);
        }
    }

    public void resoudreTicket(Utilisateur utilisateur) {
        Ticket ticket = getTicket(utilisateur);
        if (ticket == null) return;
        if (ticket.getTechnicien() == null) {
            consoleView.message("Vous devez d'abort prendre en charge le ticket");
            return;
        }
        if (ticket.getStatut() != StatutTicket.EN_COURS) {
            consoleView.message("Ce ticket est " + ticket.getStatut());
            return;
        }
        if (ticket.getTechnicien().getId() != utilisateur.getId()) {
            consoleView.message("Ce ticket a était pris en charge par un autre technicien");
            return;
        }
        String solution = "";
        while (solution.length() < 20) {
            solution = consoleView.questionRetourneString("Solution : ");

            if (solution.isEmpty()) {
                return;
            }
            if (solution.length() < 20) {
                consoleView.message("La Solution doit faire plus de 20 charactère (" + solution.length() + "/20)");
            }
        }

        ticket.setStatus(StatutTicket.RESOLU);
        ticket.setSolution(solution);
        ticket.setDate_resolution(LocalDateTime.now());
        ticketDAO.update(ticket);
        Historique historique = new Historique(StatutTicket.EN_COURS, StatutTicket.RESOLU, LocalDateTime.now(), utilisateur, ticket);
        historiqueDAO.add(historique);

    }

    public void createTicket(Utilisateur utilisateur) {

        String titre = "";
        String description = "";
        Categorie categorie = null;
        String priorite = "";

        boolean priorite_valide;

        do {
            // Si une mauvaise valeur et entré les valeurs correctes sont gardés par défaut
            String[] values = ticketView.addTicket(titre, description, categorie == null ? "" : categorie.getLibelle(), priorite);

            titre = values[0];
            description = values[1];
            categorie = categorieDAO.findByLibelle(values[2]);
            priorite = values[3];

            if (titre.isEmpty()) consoleView.message("Le titre ne doit pas être vide !");
            if (categorie == null) {
                consoleView.message("Cette catégorie n'existe pas !");
                categorieController.displayAll();
            }
            priorite_valide = false;
            for (Priorite i : Priorite.values()) {
                if (i.toString().equals(priorite)) {
                    priorite_valide = true;
                    break;
                }
            }
            if (!priorite_valide) {
                consoleView.message("Priorité Invalide !");
                for (Priorite i : Priorite.values()) {
                    System.out.println(i.toString());
                }
            }

            // Si tout les champs sont vide l'action est annulé
            if ((titre.isEmpty() && categorie == null && !priorite_valide)) {
                return;
            }

        } while (titre.isEmpty() || categorie == null || !priorite_valide);

        Ticket ticket = new Ticket(titre, description, Priorite.valueOf(priorite), StatutTicket.NOUVEAU, LocalDateTime.now(), utilisateur, categorie);
        ticketDAO.add(ticket);
        Historique historique = new Historique(null, ticket.getStatut(), LocalDateTime.now(), utilisateur, ticket);
        historiqueDAO.add(historique);
    }

}
