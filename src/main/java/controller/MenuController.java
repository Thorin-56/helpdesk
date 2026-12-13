package controller;

import model.Role;
import model.Ticket;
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
    private final UtilisateurController utilisateurController = new UtilisateurController();
    private final CommentaireController commentaireController = new CommentaireController();

    public MenuController() throws SQLException {
    }

    public void menuPrincipal(Utilisateur utilisateur) {
        String[] actions_text = {
                "Menu Ticket", "Menu Catégories", "Tableau de bord", "Profil"
        };
        int[] actions_demandeur = {0, 2, 3};
        int[] actions_technicien = {0, 1, 2, 3};
        int[] actions = (utilisateur.getRole() == Role.DEMANDEUR ? actions_demandeur : actions_technicien);

        String[] options = new String[actions.length];
        for (int i = 0; i < actions.length; i++) {
            options[i] = actions_text[actions[i]];
        }

        boolean exit = false;
        while (!exit) {

            int choix = menuView.menu(utilisateur, "Menu Pricipal", options);
            if (choix > 0 && choix <= actions.length) {
                choix = actions[choix - 1] + 1;
            } else if (choix != 0) {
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
                case 4:
                    menuProfil(utilisateur);
                    exit = utilisateur.getActif() == 0;
                    break;
                case 0:
                    exit = true;
            }

        }
    }

    public void menuAccueil() {
        String[] actions_text = {
                "Se Connecter", "S'inscrire"
        };
        Utilisateur utilisateur;
        boolean exit = false;
        while (!exit) {

            int choix = menuView.menu(null, "Accueil", actions_text);
            if (choix < 0 || choix > actions_text.length) {
                choix = -1;
            }
            switch (choix) {
                case 1:
                    utilisateur = utilisateurController.connexion();
                    if (utilisateur != null) {
                        menuPrincipal(utilisateur);
                    }
                    break;
                case 2:
                    utilisateur = utilisateurController.inscription();
                    if (utilisateur != null) {
                        menuPrincipal(utilisateur);
                    }
                    break;
                case 0:
                    exit = true;
            }

        }
    }

    public void menuProfil(Utilisateur utilisateur) {
        String[] actions_text = {
                "Voir son profil", "Modifier son profil", "Supprimer son compte"
        };

        int[] actions_demandeur = {0, 1, 2};
        int[] actions_technicien = {0, 1, 2};
        int[] actions = (utilisateur.getRole() == Role.DEMANDEUR ? actions_demandeur : actions_technicien);

        String[] options = new String[actions.length];
        for (int i = 0; i < actions.length; i++) {
            options[i] = actions_text[actions[i]];
        }

        boolean exit = false;
        while (!exit) {

            int choix = menuView.menu(utilisateur, "Profil", options);
            if (choix > 0 && choix <= actions.length) {
                choix = actions[choix - 1] + 1;
            } else if (choix != 0) {
                choix = -1;
            }
            switch (choix) {
                case 1:
                    consoleView.accueilMessage(utilisateur, "Votre Profil", true);
                    utilisateurController.displayProfil(utilisateur);
                    break;
                case 2:
                    consoleView.accueilMessage(utilisateur, "Modifier Profil", true);
                    utilisateurController.changeProfil(utilisateur);
                    break;
                case 3:
                    consoleView.accueilMessage(utilisateur, "Supprimer Profil", true);
                    exit = utilisateurController.supprimerCompte(utilisateur);
                    break;
                case 0:
                    exit = true;
            }

        }
    }

    public void menuTicket(Utilisateur utilisateur) {
        String[] actions_text = {
                "Menu Afficher Tickets", "Selectioner Tickets", "Créer un nouveau ticket"
        };
        int[] actions_demandeur = {0, 1, 2};
        int[] actions_technicien = {0, 1};
        int[] actions = (utilisateur.getRole() == Role.DEMANDEUR ? actions_demandeur : actions_technicien);

        String[] options = new String[actions.length];
        for (int i = 0; i < actions.length; i++) {
            options[i] = actions_text[actions[i]];
        }

        boolean exit = false;
        while (!exit) {

            int choix = menuView.menu(utilisateur, "Menu Ticket", options);
            if (choix > 0 && choix <= actions.length) {
                choix = actions[choix - 1] + 1;
            } else if (choix != 0) {
                choix = -1;
            }
            switch (choix) {
                case 1:
                    menuAfficherTicket(utilisateur);
                    break;
                case 2:
                    Ticket ticket = ticketController.selectTicket(utilisateur);
                    if (ticket != null) {
                        menuTicketSelect(utilisateur, ticket);
                    }
                    break;
                case 3:
                    consoleView.accueilMessage(utilisateur, "Nouveau Ticket", true);
                    ticketController.createTicket(utilisateur);
                    break;
                case 0:
                    exit = true;
            }

        }
    }

    public void menuAfficherTicket(Utilisateur utilisateur) {
        String[] actions_text = {
                "Tout les Tickets", "Par Statut", "Par Catégorie",
                "Tout vos Ticket", "Par Statut", "Par Catégorie"
        };

        int[] actions_demandeur = {3, 4, 5};
        int[] actions_technicien = {0, 1, 2, 3, 4, 5};
        int[] actions = (utilisateur.getRole() == Role.DEMANDEUR ? actions_demandeur : actions_technicien);

        String[] options = new String[actions.length];
        for (int i = 0; i < actions.length; i++) {
            options[i] = actions_text[actions[i]];
        }

        boolean exit = false;
        while (!exit) {

            int choix = menuView.menu(utilisateur, "Menu Afficher Ticket", options);
            if (choix > 0 && choix <= actions.length) {
                choix = actions[choix - 1] + 1;
            } else if (choix != 0) {
                choix = -1;
            }
            switch (choix) {
                case 1:
                    consoleView.accueilMessage(utilisateur, "Tout les Tickets", true);
                    ticketController.listAllTickets();
                    break;
                case 2:
                    consoleView.accueilMessage(utilisateur, "Tickets par Statut", true);
                    ticketController.listAllTicketsByStatut(utilisateur, true);
                    break;
                case 3:
                    consoleView.accueilMessage(utilisateur, "Tickets par Catégorie", true);
                    ticketController.listAllTicketsByCategorie(utilisateur, true);
                    break;
                case 4:
                    consoleView.accueilMessage(utilisateur, "Tout Vos Tickets", true);
                    ticketController.listAllTicketsByUtilisateur(utilisateur);
                    break;
                case 5:
                    consoleView.accueilMessage(utilisateur, "Vos Tickets par Statut", true);
                    ticketController.listAllTicketsByStatut(utilisateur, false);
                    break;
                case 6:
                    consoleView.accueilMessage(utilisateur, "Vos Tickets par Catégorie", true);
                    ticketController.listAllTicketsByCategorie(utilisateur, false);
                    break;
                case 0:
                    exit = true;
            }

        }
    }

    public void menuTicketSelect(Utilisateur utilisateur, Ticket ticket) {
        String[] actions_text = {
                "Afficher le détail", "Prendre en charge le ticket",
                "Résoudre le ticket", "Fermer le ticket",
                "Refuser la résolution", "Annuler le ticket", "Ajouter un commantaire"
        };

        int[] actions_demandeur = {0, 3, 4, 5, 6};
        int[] actions_technicien = {0, 1, 2, 6};
        int[] actions = (utilisateur.getRole() == Role.DEMANDEUR ? actions_demandeur : actions_technicien);

        String[] options = new String[actions.length];
        for (int i = 0; i < actions.length; i++) {
            options[i] = actions_text[actions[i]];
        }

        boolean exit = false;
        while (!exit) {

            int choix = menuView.menu(utilisateur, "Ticket["+ticket.getId()+"] "+ticket.getTitre(), options);
            if (choix > 0 && choix <= actions.length) {
                choix = actions[choix - 1] + 1;
            } else if (choix != 0) {
                choix = -1;
            }
            switch (choix) {
                case 1:
                    consoleView.accueilMessage(utilisateur, "Detail Ticket", true);
                    ticketController.displayTicketDetail(utilisateur, ticket);
                    break;
                case 2:
                    consoleView.accueilMessage(utilisateur, "Prendre en charge Ticket", true);
                    ticketController.takeTicket(utilisateur, ticket);
                    break;
                case 3:
                    consoleView.accueilMessage(utilisateur, "Résoudre Ticket", true);
                    ticketController.resoudreTicket(utilisateur, ticket);
                    break;
                case 4:
                    consoleView.accueilMessage(utilisateur, "Fermer Ticket", true);
                    ticketController.closeTicket(utilisateur, ticket);
                    break;
                case 5:
                    consoleView.accueilMessage(utilisateur, "Refuser Ticket Résolu", true);
                    ticketController.refuserTicketResolu(utilisateur, ticket);
                    break;
                case 6:
                    consoleView.accueilMessage(utilisateur, "Annuler Ticket", true);
                    ticketController.cancelTicket(utilisateur, ticket);
                    break;
                case 7:
                    consoleView.accueilMessage(utilisateur, "Ajouter Commentaire", true);
                    commentaireController.ajouterCommentaire(utilisateur, ticket);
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
            if (choix > 0 && choix <= actions.length) {
                choix = actions[choix - 1] + 1;
            } else if (choix != 0) {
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
