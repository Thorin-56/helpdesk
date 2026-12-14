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
    private final CommentaireController commentaireController = new CommentaireController();

    private final TicketView ticketView = new TicketView();
    private final ConsoleView consoleView = ConsoleFactory.getInstance();

    public TicketController() throws SQLException {
    }

    // Demande l'id d'un ticket et retourne celle associé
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

    // Retourn un ticket selon son id
    public Ticket selectTicket(Utilisateur utilisateur) {
        // Vérifi si il y a des tickets a affiché
        List<Ticket> ticketsPossible;
        if (utilisateur.getRole() == Role.DEMANDEUR) {
            ticketsPossible = ticketDAO.findByDemandeur(utilisateur.getId());
            if (ticketsPossible.isEmpty()) {
                consoleView.message("Vous n'avais aucun ticket", "red");
                return null;
            }
        } else {
            ticketsPossible = ticketDAO.findAll();
            if (ticketsPossible.isEmpty()) {
                consoleView.message("Il n'existe aucun Ticket", "red");
                return null;
            }
        }

        // Affiche les tickets possibles
        ticketView.displayTicketsOptions(ticketsPossible);
        Ticket ticket = getTicket(utilisateur);
        if (ticket == null) {
            consoleView.message("Selection annulé", "blue");
        }
        return ticket;
    }

    // Affiche tout les tickets
    public void listAllTickets() {
        List<Ticket> tickets = ticketDAO.findAll();
        ticketView.displayTickets(tickets);
    }

    // Affiche tout les tickets trié par statut
    public void listAllTicketsByStatut(Utilisateur utilisateur, boolean all) {
        // vérifie si il y a des tickets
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
        if (tickets.isEmpty()) {
            consoleView.message("Aucun ticket trouvé", "red");
            return;
        }

        // Affiche les tickets par Statut
        for (StatutTicket statut : StatutTicket.values()) {
            List<Ticket> ticketsStatut = new ArrayList<>();
            for (Ticket ticket : tickets) {
                if (ticket.getStatut() == statut) ticketsStatut.add(ticket);
            }
            if (ticketsStatut.isEmpty()) continue;
            System.out.println();
            consoleView.setColor("blue");
            consoleView.accueilMessage(utilisateur, statut + "", false);
            ticketView.displayTickets(ticketsStatut);
        }
    }

    // Affiche tout les tickets trié par catégorie
    public void listAllTicketsByCategorie(Utilisateur utilisateur, boolean all) {
        // vérifie si il y a des tickets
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
        if (tickets.isEmpty()) {
            consoleView.message("Aucun ticket trouvé", "red");
            return;
        }

        // Affiche les tickets par Catégorie
        for (Categorie categorie : categorieDAO.findAll()) {
            List<Ticket> ticketsCategorie = new ArrayList<>();
            for (Ticket ticket : tickets) {
                if (ticket.getCategorie().getId() == categorie.getId()) ticketsCategorie.add(ticket);
            }
            if (ticketsCategorie.isEmpty()) continue;
            System.out.println();
            consoleView.setColor("blue");
            consoleView.accueilMessage(utilisateur, categorie.getLibelle(), false);
            ticketView.displayTickets(ticketsCategorie);
        }
    }

    // Affiche les tickets lié a un utilisateur
    public void listAllTicketsByUtilisateur(Utilisateur utilisateur) {
        List<Ticket> tickets;
        if (utilisateur.getRole() == Role.DEMANDEUR) {
            tickets = ticketDAO.findByDemandeur(utilisateur.getId());
        } else {
            tickets = ticketDAO.findByTechnicien(utilisateur.getId());
        }
        ticketView.displayTickets(tickets);
    }

    // Affiche les détails du ticket
    public void displayTicketDetail(Utilisateur utilisateur, Ticket ticket) {
        List<Historique> historique = historiqueDAO.findByTicket(ticket.getId());
        ticketView.displayTicketDetails(utilisateur, ticket, historique);
        commentaireController.displayTicketCommentaire(utilisateur, ticket);
    }

    // Ferme un ticket
    public void closeTicket(Utilisateur utilisateur, Ticket ticket) {
        if (ticket.getStatut() == StatutTicket.RESOLU) {
            // met a jour le ticket
            ticket.setStatus(StatutTicket.FERME);
            ticketDAO.update(ticket);
            // Ajoute a l'historique
            Historique historique = new Historique(StatutTicket.RESOLU, StatutTicket.FERME, LocalDateTime.now(), utilisateur, ticket);
            historiqueDAO.add(historique);
            consoleView.message("Ticket a était fermé avec succès", "green");
        } else {
            consoleView.message("Le ticket doit être : RESOLU", "red");
        }
    }

    // refuse la résolution du ticket (RESOLU => EN_COURS)
    public void refuserTicketResolu(Utilisateur utilisateur, Ticket ticket) {
        if (ticket.getStatut() == StatutTicket.RESOLU) {
            // met a jour le ticket
            ticket.setStatus(StatutTicket.EN_COURS);
            ticket.setDateResolution(null);
            ticket.setSolution(null);
            ticketDAO.update(ticket);
            // Ajoute a l'historique
            Historique historique = new Historique(StatutTicket.RESOLU, StatutTicket.EN_COURS, LocalDateTime.now(), utilisateur, ticket);
            historiqueDAO.add(historique);
            consoleView.message("La résolution du ticket a était refusé", "green");
        } else {
            consoleView.message("Le ticket doit être : RESOLU", "red");
        }
    }

    // Annule un ticket
    public void cancelTicket(Utilisateur utilisateur, Ticket ticket) {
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

    // prend en charge un ticket
    public void takeTicket(Utilisateur utilisateur, Ticket ticket) {
        // Vérifi si le ticket est NOUVEAU
        if (ticket.getStatut() != StatutTicket.NOUVEAU) {
            consoleView.message("Le ticket doit être NOUVEAU", "red");
            return;
        }

        // met a jour le ticket
        ticket.setTechnicien(utilisateur);
        ticket.setStatus(StatutTicket.EN_COURS);
        ticketDAO.update(ticket);
        // Ajoute a l'historique
        Historique historique = new Historique(StatutTicket.NOUVEAU, StatutTicket.EN_COURS, LocalDateTime.now(), utilisateur, ticket);
        historiqueDAO.add(historique);
        consoleView.message("Ticket prix en charge avec succès", "green");

    }

    // Résoud le ticket
    public void resoudreTicket(Utilisateur utilisateur, Ticket ticket) {
        // Vérifi si le ticket est EN_COURS
        if (ticket.getStatut() != StatutTicket.EN_COURS) {
            consoleView.message("Ce ticket est " + ticket.getStatut(), "red");
            return;
        }
        // Vérifi si le ticket est pris en charge
        if (ticket.getTechnicien() == null) {
            consoleView.message("Vous devez d'abort prendre en charge le ticket", "red");
            return;
        }
        // Vérifi si le ticket est pris en charge par cet utilisateur
        if (ticket.getTechnicien().getId() != utilisateur.getId()) {
            consoleView.message("Ce ticket a était pris en charge par un autre technicien", "red");
            return;
        }

        // Demande la solution
        String solution = "";
        while (solution.length() < 20) {
            solution = consoleView.questionRetourneString("Solution : ", 20);

            if (solution.isEmpty()) {
                consoleView.message("Resolution annulé", "blue");
                return;
            }
        }

        // Met a jour le ticket
        ticket.setStatus(StatutTicket.RESOLU);
        ticket.setSolution(solution);
        ticket.setDateResolution(LocalDateTime.now());
        ticketDAO.update(ticket);
        // Ajout a l'historique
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

            // Vérifi la priorité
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

        // met a jour le ticket
        Ticket ticket = new Ticket(titre, description, Priorite.valueOf(priorite), StatutTicket.NOUVEAU, LocalDateTime.now(), utilisateur, categorie);
        ticketDAO.add(ticket);
        // Ajoute a l'historique
        Historique historique = new Historique(null, ticket.getStatut(), LocalDateTime.now(), utilisateur, ticket);
        historiqueDAO.add(historique);
        consoleView.message("Ticket crée avec succès", "green");
    }

}
