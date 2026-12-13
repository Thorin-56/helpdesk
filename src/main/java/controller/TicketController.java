package controller;

import dao.*;
import model.*;
import util.ConsoleFactory;
import view.ConsoleView;
import view.TicketView;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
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
        Integer id = consoleView.questionRetourneEntier("Id du ticket [enter pour annuler] : ");
        if (id == null) return null;
        Ticket ticket = ticketDAO.find(id);
        if (ticket == null) {
            consoleView.message("Ticket Invalide", "red");
            return null;
        }
        if (utilisateur.getRole() == Role.DEMANDEUR && ticket.getDemandeur().getId() != utilisateur.getId()) {
            consoleView.message("Accès refusé", "red");
            return null;
        }
        return ticket;
    }

    public void listAllTickets() {
        List<Ticket> tickets = ticketDAO.findAll();
        ticketView.displayTickets(tickets);
    }

    public void listAllTicketsByStatut(Utilisateur utilisateur, boolean all) {
        List<Ticket> tickets;
        if (utilisateur.getRole() == Role.DEMANDEUR) {
            tickets = ticketDAO.findByDemandeur(utilisateur.getId());
        } else {
            if (!all) {
                tickets = ticketDAO.findByTechnicien(utilisateur.getId());
            } else {
                tickets = ticketDAO.findAll();
            }
        }

        for (StatutTicket statut : StatutTicket.values()) {
            List<Ticket> ticketsStatut = new ArrayList<>();
            for (Ticket ticket : tickets) {
                if (ticket.getStatut() == statut) ticketsStatut.add(ticket);
            }
            if (ticketsStatut.isEmpty()) continue;
            System.out.println();
            consoleView.accueilMessage(utilisateur, statut + "", false);
            ticketView.displayTickets(ticketsStatut);
        }
    }

    public void listAllTicketsByCategorie(Utilisateur utilisateur, boolean all) {
        List<Ticket> tickets;
        if (utilisateur.getRole() == Role.DEMANDEUR) {
            tickets = ticketDAO.findByDemandeur(utilisateur.getId());
        } else {
            if (!all) {
                tickets = ticketDAO.findByTechnicien(utilisateur.getId());
            } else {
                tickets = ticketDAO.findAll();
            }
        }

        for (Categorie categorie : categorieDAO.findAll()) {
            List<Ticket> ticketsCategorie = new ArrayList<>();
            for (Ticket ticket : tickets) {
                if (ticket.getCategorie().getId() == categorie.getId()) ticketsCategorie.add(ticket);
            }
            if (ticketsCategorie.isEmpty()) continue;
            System.out.println();
            consoleView.accueilMessage(utilisateur, categorie.getLibelle(), false);
            ticketView.displayTickets(ticketsCategorie);
        }
    }

    public void listAllTicketsByUtilisateur(Utilisateur utilisateur) {
        List<Ticket> tickets;
        if (utilisateur.getRole() == Role.DEMANDEUR) {
            tickets = ticketDAO.findByDemandeur(utilisateur.getId());
        } else {
            tickets = ticketDAO.findByTechnicien(utilisateur.getId());
        }
        ticketView.displayTickets(tickets);
    }


    public void displayTicketDetail(Utilisateur utilisateur) {

        List<Ticket> ticketsPossible;
        if (utilisateur.getRole() == Role.DEMANDEUR) {
            ticketsPossible = ticketDAO.findByDemandeur(utilisateur.getId());
            if (ticketsPossible.isEmpty()) {
                consoleView.message("Vous n'avais aucun ticket", "red");
                return;
            }
        } else {
            ticketsPossible = ticketDAO.findAll();
            if (ticketsPossible.isEmpty()) {
                consoleView.message("Il n'existe aucun Ticket", "red");
                return;
            }

        }
        ticketView.displayTicketsOptions(ticketsPossible);
        Ticket ticket = getTicket(utilisateur);
        if (ticket == null) {
            consoleView.message("Affichage annulé", "blue");
            return;
        }
        List<Historique> historique = historiqueDAO.findByTicket(ticket.getId());
        ticketView.displayTicketDetails(ticket, historique);
    }

    public void closeTicket(Utilisateur utilisateur) {
        List<Ticket> ticketsPossible = ticketDAO.findByDemandeurAndStatus(utilisateur.getId(), StatutTicket.RESOLU);
        if (ticketsPossible.isEmpty()) {
            consoleView.message("Aucun Ticket Résolu a fermer", "red");
            return;
        }
        ticketView.displayTicketsOptions(ticketsPossible);
        Ticket ticket = getTicket(utilisateur);
        if (ticket == null) {
            consoleView.message("Fermeture annulé", "blue");
            return;
        }

        if (ticket.getStatut() == StatutTicket.RESOLU) {
            ticket.setStatus(StatutTicket.FERME);
            ticketDAO.update(ticket);
            Historique historique = new Historique(StatutTicket.RESOLU, StatutTicket.FERME, LocalDateTime.now(), utilisateur, ticket);
            historiqueDAO.add(historique);
            consoleView.message("Ticket a était fermé avec succès", "green");
        } else {
            consoleView.message("Le ticket doit être : RESOLU", "red");
        }
    }

    public void refuserTicketResolu(Utilisateur utilisateur) {
        List<Ticket> ticketsPossible = ticketDAO.findByDemandeurAndStatus(utilisateur.getId(), StatutTicket.RESOLU);
        if (ticketsPossible.isEmpty()) {
            consoleView.message("Aucun Ticket Résolu a refuser", "red");
            return;
        }
        ticketView.displayTicketsOptions(ticketsPossible);
        Ticket ticket = getTicket(utilisateur);
        if (ticket == null) {
            consoleView.message("Refu annulé", "blue");
            return;
        }

        if (ticket.getStatut() == StatutTicket.RESOLU) {
            ticket.setStatus(StatutTicket.EN_COURS);
            ticket.setDate_resolution(null);
            ticket.setSolution(null);
            ticketDAO.update(ticket);
            Historique historique = new Historique(StatutTicket.RESOLU, StatutTicket.EN_COURS, LocalDateTime.now(), utilisateur, ticket);
            historiqueDAO.add(historique);
            consoleView.message("La résolution du ticket a était refusé", "green");
        } else {
            consoleView.message("Le ticket doit être : RESOLU", "red");
        }
    }

    public void cancelTicket(Utilisateur utilisateur) {
        List<Ticket> ticketsPossible = ticketDAO.findByDemandeurAndStatus(utilisateur.getId(), StatutTicket.NOUVEAU);
        if (ticketsPossible.isEmpty()) {
            consoleView.message("Aucun Nouveau Ticket a annuler", "red");
            return;
        }
        ticketView.displayTicketsOptions(ticketsPossible);
        Ticket ticket = getTicket(utilisateur);
        if (ticket == null) {
            consoleView.message("Annulation annulé", "blue");
            return;
        }
        if (ticket.getStatut() == StatutTicket.NOUVEAU) {
            ticket.setStatus(StatutTicket.ANNULE);
            ticketDAO.update(ticket);
            Historique historique = new Historique(StatutTicket.NOUVEAU, StatutTicket.ANNULE, LocalDateTime.now(), utilisateur, ticket);
            historiqueDAO.add(historique);
            consoleView.message("le ticket a était annulé", "green");
        } else {
            consoleView.message("Le ticket doit être : NOUVEAU", "red");
        }
    }

    public void takeTicket(Utilisateur utilisateur) {
        List<Ticket> ticketsPossible = ticketDAO.findByStatut(StatutTicket.NOUVEAU);
        if (ticketsPossible.isEmpty()) {
            consoleView.message("Aucun Nouveau ticket a prendre", "red");
            return;
        }
        ticketView.displayTicketsOptions(ticketsPossible);
        Ticket ticket = getTicket(utilisateur);
        if (ticket == null) {
            consoleView.message("Pris en charge annulé", "blue");
            return;
        }
        if (ticket.getTechnicien() != null) {
            consoleView.message("Le ticket a déjà était pris par " + ticket.getTechnicien().getIdentity(), "red");
            return;
        }
        if (ticket.getStatut() == StatutTicket.NOUVEAU) {
            ticket.setTechnicien(utilisateur);
            ticket.setStatus(StatutTicket.EN_COURS);
            ticketDAO.update(ticket);
            Historique historique = new Historique(StatutTicket.NOUVEAU, StatutTicket.EN_COURS, LocalDateTime.now(), utilisateur, ticket);
            historiqueDAO.add(historique);
            consoleView.message("Ticket prix en charge avec succès", "green");
        }
    }

    public void resoudreTicket(Utilisateur utilisateur) {
        List<Ticket> ticketsPossible = ticketDAO.findByTechnicienAndStatus(utilisateur.getId(), StatutTicket.EN_COURS);
        if (ticketsPossible.isEmpty()) {
            consoleView.message("Vous n'avez aucun Ticket en cours a résoudre", "red");
            return;
        }
        ticketView.displayTicketsOptions(ticketsPossible);
        Ticket ticket = getTicket(utilisateur);
        if (ticket == null) {
            consoleView.message("Resolution annulé", "blue");
            return;
        }
        if (ticket.getTechnicien() == null) {
            consoleView.message("Vous devez d'abort prendre en charge le ticket", "red");
            return;
        }
        if (ticket.getStatut() != StatutTicket.EN_COURS) {
            consoleView.message("Ce ticket est " + ticket.getStatut(), "red");
            return;
        }
        if (ticket.getTechnicien().getId() != utilisateur.getId()) {
            consoleView.message("Ce ticket a était pris en charge par un autre technicien", "red");
            return;
        }
        String solution = "";
        while (solution.length() < 20) {
            solution = consoleView.questionRetourneString("Solution : ");

            if (solution.isEmpty()) {
                consoleView.message("Resolution annulé", "blue");
                return;
            }
            if (solution.length() < 20) {
                consoleView.message("La Solution doit faire plus de 20 charactère (" + solution.length() + "/20)", "yellow");
            }
        }

        ticket.setStatus(StatutTicket.RESOLU);
        ticket.setSolution(solution);
        ticket.setDate_resolution(LocalDateTime.now());
        ticketDAO.update(ticket);
        Historique historique = new Historique(StatutTicket.EN_COURS, StatutTicket.RESOLU, LocalDateTime.now(), utilisateur, ticket);
        historiqueDAO.add(historique);
        consoleView.message("Ticket marqué comme résolu", "green");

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

            if (titre.isEmpty()) consoleView.message("Le titre ne doit pas être vide !", "yellow");
            if (categorie == null) {
                consoleView.message("Cette catégorie n'existe pas !", "yellow");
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
                consoleView.message("Priorité Invalide !", "yellow");
                for (Priorite i : Priorite.values()) {
                    System.out.println(i.toString());
                }
            }

            // Si tout les champs sont vide l'action est annulé
            if ((titre.isEmpty() && categorie == null && !priorite_valide)) {
                consoleView.message("Ajout annulé", "blue");
                return;
            }

        } while (titre.isEmpty() || categorie == null || !priorite_valide);

        Ticket ticket = new Ticket(titre, description, Priorite.valueOf(priorite), StatutTicket.NOUVEAU, LocalDateTime.now(), utilisateur, categorie);
        ticketDAO.add(ticket);
        Historique historique = new Historique(null, ticket.getStatut(), LocalDateTime.now(), utilisateur, ticket);
        historiqueDAO.add(historique);
        consoleView.message("Ticket crée avec succès", "green");
    }

}
