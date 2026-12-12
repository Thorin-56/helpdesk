package controller;

import model.Role;
import model.Utilisateur;
import util.ConsoleFactory;
import view.ConsoleView;
import view.MenuView;

import java.sql.SQLException;

public class MenuController {
    private final ConsoleView consoleView = ConsoleFactory.getInstance();
    private final MenuView menuView = new MenuView();
    private final TicketController ticketController = new TicketController();
    private final CategorieController categorieController = new CategorieController();
    private final TableauDeBordController tableauDeBordController = new TableauDeBordController();

    public MenuController() throws SQLException {
    }

    public void menu(Utilisateur utilisateur) {
        String[] actions_text = {
                "Menu Ticket", "Menu Catégories", "Tableau de bord"
        };
        int[] actions_demandeur = {0, 2};
        int[] actions_technicien = {0, 1, 2};
        int[] actions = (utilisateur.getRole() == Role.DEMANDEUR ? actions_demandeur : actions_technicien);

        String[] options = new String[actions.length];
        for (int i = 0; i < actions.length; i++) {
            options[i] = actions_text[actions[i]];
        }

        boolean exit = false;
        while (!exit) {

            int choix = menuView.menu(utilisateur, "Menu Pricipal", options);
            if (choix > 0 && choix <= actions.length){
                choix = actions[choix - 1] + 1;
            } else if (choix != 0){
                choix = -1;
            }
            switch (choix) {
                case 1:
                    menuTicket(utilisateur);
                    break;
                case 2:
                    menuCategorie(utilisateur);
                    break;
                case 3:
                    consoleView.accueilMessage(utilisateur, "Tableau de Bord", true);
                    tableauDeBordController.tableauDeBord(utilisateur);
                    break;
                case 0:
                    exit = true;
            }

        }
    }

    public void menuTicket(Utilisateur utilisateur) {
        String[] actions_text = {
                "Lister les tickets", "Lister les tickets", "Afficher le détail d'un ticket", "Prendre en charge un ticket",
                "Résoudre un ticket", "Créer un nouveau ticket", "Annuler un ticket",
                "Fermer un ticket résolu", "Refuser un ticket résolu"
        };
        int[] actions_demandeur = {1, 2, 5, 6, 7, 8};
        int[] actions_technicien = {0, 2, 3, 4};
        int[] actions = (utilisateur.getRole() == Role.DEMANDEUR ? actions_demandeur : actions_technicien);

        String[] options = new String[actions.length];
        for (int i = 0; i < actions.length; i++) {
            options[i] = actions_text[actions[i]];
        }

        boolean exit = false;
        while (!exit) {

            int choix = menuView.menu(utilisateur, "Menu Ticket", options);
            if (choix > 0 && choix <= actions.length){
                choix = actions[choix - 1] + 1;
            } else if (choix != 0){
                choix = -1;
            }
            switch (choix) {
                case 1:
                    consoleView.accueilMessage(utilisateur, "Listes Tickets", true);
                    ticketController.listAllTickets();
                    break;
                case 2:
                    consoleView.accueilMessage(utilisateur, "Vos Tickets", true);
                    ticketController.listAllTicketsByDemandeur(utilisateur.getId());
                    break;
                case 3:
                    consoleView.accueilMessage(utilisateur, "Detail Ticket", true);
                    ticketController.displayTicketDetail(utilisateur);
                    break;
                case 4:
                    consoleView.accueilMessage(utilisateur, "Prendre en charge un Ticket", true);
                    ticketController.takeTicket(utilisateur);
                    break;
                case 5:
                    consoleView.accueilMessage(utilisateur, "Résoudre Ticket", true);
                    ticketController.resoudreTicket(utilisateur);
                    break;
                case 6:
                    consoleView.accueilMessage(utilisateur, "Nouveau Ticket", true);
                    ticketController.createTicket(utilisateur);
                    break;
                case 7:
                    consoleView.accueilMessage(utilisateur, "Annuler Ticket", true);
                    ticketController.cancelTicket(utilisateur);
                    break;
                case 8:
                    consoleView.accueilMessage(utilisateur, "Fermer Ticket", true);
                    ticketController.closeTicket(utilisateur);
                    break;
                case 9:
                    consoleView.accueilMessage(utilisateur, "Refuser Ticket Résolu", true);
                    ticketController.refuserTicketResolu(utilisateur);
                    break;
                case 0:
                    exit = true;
            }

        }
    }

    public void menuCategorie(Utilisateur utilisateur) {
        String[] actions_text = {
                "Lister les catégories", "Ajouter un catégorie", "Renommer une catégorie"
        };
        int[] actions_demandeur = {};
        int[] actions_technicien = {0, 1, 2};
        int[] actions = (utilisateur.getRole() == Role.DEMANDEUR ? actions_demandeur : actions_technicien);

        String[] options = new String[actions.length];
        for (int i = 0; i < actions.length; i++) {
            options[i] = actions_text[actions[i]];
        }

        boolean exit = false;
        while (!exit) {

            int choix = menuView.menu(utilisateur, "Menu Catégorie", options);
            if (choix > 0 && choix <= actions.length){
                choix = actions[choix - 1] + 1;
            } else if (choix != 0){
                choix = -1;
            }
            switch (choix) {
                case 1:
                    consoleView.accueilMessage(utilisateur, "Les Catégories", true);
                    categorieController.displayAll();
                    break;
                case 2:
                    consoleView.accueilMessage(utilisateur, "Nouvelle Catégorie", true);
                    categorieController.addCategorie();
                    break;
                case 3:
                    consoleView.accueilMessage(utilisateur, "Renommer Catégorie", true);
                    categorieController.renameCategorie();
                    break;
                case 0:
                    exit = true;
            }
        }
    }
}
