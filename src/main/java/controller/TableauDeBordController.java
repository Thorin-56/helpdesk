package controller;

import dao.CategorieDAO;
import dao.CategorieDAOImpl;
import dao.TicketDAO;
import dao.TicketDAOImpl;
import model.*;
import view.TableauDeBordView;

import java.sql.SQLException;
import java.time.Duration;
import java.util.List;

public class TableauDeBordController {
    private final TableauDeBordView tableauDeBordView = new TableauDeBordView();
    private final TicketDAO ticketDAO = new TicketDAOImpl();
    private final CategorieDAO categorieDAO = new CategorieDAOImpl();

    public TableauDeBordController() throws SQLException {
    }

    public void tableauDeBordTechnicien(Utilisateur utilisateur) {
        List<Categorie> categories = categorieDAO.findall();
        List<Ticket> tousLesTickets = ticketDAO.findAll();
        List<Ticket> mesTickets = ticketDAO.findByTechnicien(utilisateur.getId());

        int[] mesStatuts = compterParStatut(mesTickets);

        tableauDeBordView.tableauDeBordTechnicien(
                utilisateur,
                categories,
                compterParStatut(tousLesTickets),
                compterParCategorie(tousLesTickets, categories),
                tempsMoyen(tousLesTickets),
                new int[]{mesStatuts[1], mesStatuts[2], mesStatuts[3]},
                compterParCategorie(mesTickets, categories),
                tempsMoyen(mesTickets)
        );
    }

    public void tableauDeBordDemandeur(Utilisateur utilisateur) {
        List<Categorie> categories = categorieDAO.findall();
        List<Ticket> mesTickets = ticketDAO.findByDemandeur(utilisateur.getId());

        tableauDeBordView.tableauDeBordDemandeur(
                utilisateur,
                categories,
                compterParStatut(mesTickets),
                compterParCategorie(mesTickets, categories),
                tempsMoyen(mesTickets)
        );
    }

    public void tableauDeBord(Utilisateur utilisateur) {
        if (utilisateur.getRole() == Role.DEMANDEUR) {
            tableauDeBordDemandeur(utilisateur);
        } else {
            tableauDeBordTechnicien(utilisateur);
        }
    }

    private int[] compterParStatut(List<Ticket> tickets) {
        int[] total = new int[5];
        for (Ticket ticket : tickets) {
            if (ticket.getStatut() == StatutTicket.NOUVEAU) total[0]++;
            else if (ticket.getStatut() == StatutTicket.EN_COURS) total[1]++;
            else if (ticket.getStatut() == StatutTicket.RESOLU) total[2]++;
            else if (ticket.getStatut() == StatutTicket.FERME) total[3]++;
            else if (ticket.getStatut() == StatutTicket.ANNULE) total[4]++;
        }
        return total;
    }

    private int[] compterParCategorie(List<Ticket> tickets, List<Categorie> categories) {
        int[] total = new int[categories.size()];
        for (Ticket ticket : tickets) {
            for (int i = 0; i < categories.size(); i++) {
                if (ticket.getCategorie().getId() == categories.get(i).getId()) {
                    total[i]++;
                }
            }
        }
        return total;
    }

    private long tempsMoyen(List<Ticket> tickets) {
        long somme = 0;
        int nombre = 0;
        for (Ticket ticket : tickets) {
            if (ticket.getStatut() == StatutTicket.FERME) {
                somme += Duration.between(ticket.getDate_creation(), ticket.getDate_resolutuon()).toSeconds();
                nombre++;
            }
        }
        if (nombre == 0) return 0;
        return somme / nombre;
    }
}
