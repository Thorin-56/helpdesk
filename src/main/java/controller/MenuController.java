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

    // Menu principal affiché après s'être connecté
    public void menuPrincipal(Utilisateur utilisateur) {
        // action possible
        String[] actions_text = {
                "Menu Ticket", "Menu Catégories", "Tableau de bord", "Profil"
        };
        // index de `actions_text` autorisé au demandeurs
        int[] actions_demandeur = {0, 2, 3};
        // index de `actions_text` autorisé aux techniciens
        int[] actions_technicien = {0, 1, 2, 3};

        // récupère le bon tableau d'index celon le role de l'utilisateur
        int[] actions = (utilisateur.getRole() == Role.DEMANDEUR ? actions_demandeur : actions_technicien);

        // récupère les actions de `actions_text` accèssible a l'utilisteur
        String[] options = new String[actions.length];
        for (int i = 0; i < actions.length; i++) {
            options[i] = actions_text[actions[i]];
        }

        // Boucle sur le menu
        boolean exit = false;
        while (!exit) {

            // Affiche le menu et demande de choisir une option
            int choix = menuView.menu(utilisateur, "Menu Pricipal", options);
            if (choix > 0 && choix <= actions.length) {
                choix = actions[choix - 1] + 1;
            } else if (choix != 0) {
                choix = -1;
            }
            switch (choix) {
                case 1:
                    menuTicket(utilisateur);    // Se déplace sur le Menu Ticket
                    break;
                case 2:
                    menuCategorie(utilisateur); // Se déplace sur le Menu Catégorie
                    break;
                case 3:
                    // Affiche le Tableau de Bord
                    consoleView.accueilMessage(utilisateur, "Tableau de Bord", true);
                    tableauDeBordController.tableauDeBord(utilisateur);
                    break;
                case 4:
                    // Se déplace sur le Menu Profil
                    menuProfil(utilisateur);
                    exit = utilisateur.getActif() == 0;
                    break;
                case 0:
                    // Quitter
                    exit = true;
            }

        }
    }

    public void menuAccueil() {
        // action possible
        String[] actions_text = {
                "Se Connecter", "S'inscrire"
        };
        Utilisateur utilisateur;
        // Boucle sur le menu
        boolean exit = false;
        while (!exit) {

            // Affiche le menu et demande de choisir une option
            int choix = menuView.menu(null, "Accueil", actions_text);
            if (choix < 0 || choix > actions_text.length) {
                choix = -1;
            }
            switch (choix) {
                case 1:
                    // Connexion
                    utilisateur = utilisateurController.connexion();
                    if (utilisateur != null) {
                        menuPrincipal(utilisateur);
                    }
                    break;
                case 2:
                    // Inscription
                    utilisateur = utilisateurController.inscription();
                    if (utilisateur != null) {
                        menuPrincipal(utilisateur);
                    }
                    break;
                case 0:
                    // Quitte le menu
                    exit = true;
            }

        }
    }

    public void menuProfil(Utilisateur utilisateur) {
        // action possible
        String[] actions_text = {
                "Voir son profil", "Modifier son profil", "Supprimer son compte"
        };

        // index de `actions_text` autorisé au demandeurs
        int[] actions_demandeur = {0, 1, 2};
        // index de `actions_text` autorisé aux techniciens
        int[] actions_technicien = {0, 1, 2};
        // récupère le bon tableau d'index celon le role de l'utilisateur
        int[] actions = (utilisateur.getRole() == Role.DEMANDEUR ? actions_demandeur : actions_technicien);

        // récupère les actions de `actions_text` accèssible a l'utilisteur
        String[] options = new String[actions.length];
        for (int i = 0; i < actions.length; i++) {
            options[i] = actions_text[actions[i]];
        }

        // Boucle sur le menu
        boolean exit = false;
        while (!exit) {

            // Affiche le menu et demande de choisir une option
            int choix = menuView.menu(utilisateur, "Profil", options);
            if (choix > 0 && choix <= actions.length) {
                choix = actions[choix - 1] + 1;
            } else if (choix != 0) {
                choix = -1;
            }
            switch (choix) {
                case 1:
                    // Affiche le profil
                    consoleView.accueilMessage(utilisateur, "Votre Profil", true);
                    utilisateurController.displayProfil(utilisateur);
                    break;
                case 2:
                    // Modifier le profil
                    consoleView.accueilMessage(utilisateur, "Modifier Profil", true);
                    utilisateurController.changeProfil(utilisateur);
                    break;
                case 3:
                    // Modifier le profil
                    consoleView.accueilMessage(utilisateur, "Supprimer Profil", true);
                    exit = utilisateurController.supprimerCompte(utilisateur);
                    break;
                case 0:
                    // Quiter le Menu
                    exit = true;
            }
        }
    }

    public void menuTicket(Utilisateur utilisateur) {
        // action possible
        String[] actions_text = {
                "Menu Afficher Tickets", "Selectioner Tickets", "Créer un nouveau ticket"
        };
        // index de `actions_text` autorisé au demandeurs
        int[] actions_demandeur = {0, 1, 2};
        // index de `actions_text` autorisé aux techniciens
        int[] actions_technicien = {0, 1};
        // récupère le bon tableau d'index celon le role de l'utilisateur
        int[] actions = (utilisateur.getRole() == Role.DEMANDEUR ? actions_demandeur : actions_technicien);

        // récupère les actions de `actions_text` accèssible a l'utilisteur
        String[] options = new String[actions.length];
        for (int i = 0; i < actions.length; i++) {
            options[i] = actions_text[actions[i]];
        }

        // Boucle sur le menu
        boolean exit = false;
        while (!exit) {

            // Affiche le menu et demande de choisir une option
            int choix = menuView.menu(utilisateur, "Menu Ticket", options);
            if (choix > 0 && choix <= actions.length) {
                choix = actions[choix - 1] + 1;
            } else if (choix != 0) {
                choix = -1;
            }
            switch (choix) {
                case 1:
                    // Menu affichage
                    menuAfficherTicket(utilisateur);
                    break;
                case 2:
                    // Selection d'un ticket
                    Ticket ticket = ticketController.selectTicket(utilisateur);
                    if (ticket != null) {
                        // Menu Ticket Selectionné
                        menuTicketSelect(utilisateur, ticket);
                    }
                    break;
                case 3:
                    // Créer un ticket
                    consoleView.accueilMessage(utilisateur, "Nouveau Ticket", true);
                    ticketController.createTicket(utilisateur);
                    break;
                case 0:
                    exit = true;
            }

        }
    }

    public void menuAfficherTicket(Utilisateur utilisateur) {
        // action possible
        String[] actions_text = {
                "Tout les Tickets", "Par Statut", "Par Catégorie",
                "Tout vos Ticket", "Par Statut", "Par Catégorie"
        };

        // index de `actions_text` autorisé au demandeurs
        int[] actions_demandeur = {3, 4, 5};
        // index de `actions_text` autorisé aux techniciens
        int[] actions_technicien = {0, 1, 2, 3, 4, 5};
        // récupère le bon tableau d'index celon le role de l'utilisateur
        int[] actions = (utilisateur.getRole() == Role.DEMANDEUR ? actions_demandeur : actions_technicien);

        // récupère les actions de `actions_text` accèssible a l'utilisteur
        String[] options = new String[actions.length];
        for (int i = 0; i < actions.length; i++) {
            options[i] = actions_text[actions[i]];
        }

        // Boucle sur le menu
        boolean exit = false;
        while (!exit) {

            // Affiche le menu et demande de choisir une option
            int choix = menuView.menu(utilisateur, "Menu Afficher Ticket", options);
            if (choix > 0 && choix <= actions.length) {
                choix = actions[choix - 1] + 1;
            } else if (choix != 0) {
                choix = -1;
            }
            switch (choix) {
                case 1:
                    // Affiche tout les tickets
                    consoleView.accueilMessage(utilisateur, "Tout les Tickets", true);
                    ticketController.listAllTickets();
                    break;
                case 2:
                    // Affiche touts les tickets par Status
                    consoleView.accueilMessage(utilisateur, "Tickets par Statut", true);
                    ticketController.listAllTicketsByStatut(utilisateur, true);
                    break;
                case 3:
                    // Affiche touts les tickets par Catégorie
                    consoleView.accueilMessage(utilisateur, "Tickets par Catégorie", true);
                    ticketController.listAllTicketsByCategorie(utilisateur, true);
                    break;
                case 4:
                    // Affiche touts les tickets d'un utilisateur
                    consoleView.accueilMessage(utilisateur, "Tout Vos Tickets", true);
                    ticketController.listAllTicketsByUtilisateur(utilisateur);
                    break;
                case 5:
                    // Affiche touts les tickets d'un utilisateur par statut
                    consoleView.accueilMessage(utilisateur, "Vos Tickets par Statut", true);
                    ticketController.listAllTicketsByStatut(utilisateur, false);
                    break;
                case 6:
                    // Affiche touts les tickets d'un utilisateur par catégorie
                    consoleView.accueilMessage(utilisateur, "Vos Tickets par Catégorie", true);
                    ticketController.listAllTicketsByCategorie(utilisateur, false);
                    break;
                case 0:
                    // Quiter le menu
                    exit = true;
            }
        }
    }

    public void menuTicketSelect(Utilisateur utilisateur, Ticket ticket) {
        // action possible
        String[] actions_text = {
                "Afficher le détail", "Prendre en charge le ticket",
                "Résoudre le ticket", "Fermer le ticket",
                "Refuser la résolution", "Annuler le ticket", "Ajouter un commantaire"
        };

        // index de `actions_text` autorisé au demandeurs
        int[] actions_demandeur = {0, 3, 4, 5, 6};
        // index de `actions_text` autorisé aux techniciens
        int[] actions_technicien = {0, 1, 2, 6};
        // récupère le bon tableau d'index celon le role de l'utilisateur
        int[] actions = (utilisateur.getRole() == Role.DEMANDEUR ? actions_demandeur : actions_technicien);

        // récupère les actions de `actions_text` accèssible a l'utilisteur
        String[] options = new String[actions.length];
        for (int i = 0; i < actions.length; i++) {
            options[i] = actions_text[actions[i]];
        }

        // Boucle sur le menu
        boolean exit = false;
        while (!exit) {

            // Affiche le menu et demande de choisir une option
            int choix = menuView.menu(utilisateur, "Ticket["+ticket.getId()+"] "+ticket.getTitre(), options);
            if (choix > 0 && choix <= actions.length) {
                choix = actions[choix - 1] + 1;
            } else if (choix != 0) {
                choix = -1;
            }
            switch (choix) {
                case 1:
                    // Affiche les détail du ticket
                    consoleView.accueilMessage(utilisateur, "Detail Ticket", true);
                    ticketController.displayTicketDetail(utilisateur, ticket);
                    break;
                case 2:
                    // Prendre en charge un ticket
                    consoleView.accueilMessage(utilisateur, "Prendre en charge Ticket", true);
                    ticketController.takeTicket(utilisateur, ticket);
                    break;
                case 3:
                    // Résoudre un ticket
                    consoleView.accueilMessage(utilisateur, "Résoudre Ticket", true);
                    ticketController.resoudreTicket(utilisateur, ticket);
                    break;
                case 4:
                    // Fermer un ticket
                    consoleView.accueilMessage(utilisateur, "Fermer Ticket", true);
                    ticketController.closeTicket(utilisateur, ticket);
                    break;
                case 5:
                    // Refuser un ticket
                    consoleView.accueilMessage(utilisateur, "Refuser Ticket Résolu", true);
                    ticketController.refuserTicketResolu(utilisateur, ticket);
                    break;
                case 6:
                    // Annuler un ticket
                    consoleView.accueilMessage(utilisateur, "Annuler Ticket", true);
                    ticketController.cancelTicket(utilisateur, ticket);
                    break;
                case 7:
                    // Ajouter un commentaire
                    consoleView.accueilMessage(utilisateur, "Ajouter Commentaire", true);
                    commentaireController.ajouterCommentaire(utilisateur, ticket);
                    break;
                case 0:
                    // Quitter le menu
                    exit = true;
            }

        }
    }

    public void menuCategorie(Utilisateur utilisateur) {
        // action possible
        String[] actions_text = {
                "Lister les catégories", "Ajouter un catégorie", "Renommer une catégorie"
        };
        // index de `actions_text` autorisé au demandeurs
        int[] actions_demandeur = {};
        // index de `actions_text` autorisé aux techniciens
        int[] actions_technicien = {0, 1, 2};
        // récupère le bon tableau d'index celon le role de l'utilisateur
        int[] actions = (utilisateur.getRole() == Role.DEMANDEUR ? actions_demandeur : actions_technicien);

        // récupère les actions de `actions_text` accèssible a l'utilisteur
        String[] options = new String[actions.length];
        for (int i = 0; i < actions.length; i++) {
            options[i] = actions_text[actions[i]];
        }

        // Boucle sur le menu
        boolean exit = false;
        while (!exit) {

            // Affiche le menu et demande de choisir une option
            int choix = menuView.menu(utilisateur, "Menu Catégorie", options);
            if (choix > 0 && choix <= actions.length) {
                choix = actions[choix - 1] + 1;
            } else if (choix != 0) {
                choix = -1;
            }
            switch (choix) {
                case 1:
                    // Affiche les Catégorie
                    consoleView.accueilMessage(utilisateur, "Les Catégories", true);
                    categorieController.displayAll();
                    break;
                case 2:
                    // Crée une Catégorie
                    consoleView.accueilMessage(utilisateur, "Nouvelle Catégorie", true);
                    categorieController.addCategorie();
                    break;
                case 3:
                    // Renommer une Catégorie
                    consoleView.accueilMessage(utilisateur, "Renommer Catégorie", true);
                    categorieController.renameCategorie();
                    break;
                case 0:
                    // Quiter le menu
                    exit = true;
            }
        }
    }
}
