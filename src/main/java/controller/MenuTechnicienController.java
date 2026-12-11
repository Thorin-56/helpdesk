package controller;

import model.Utilisateur;
import view.MenuTechnicienView;

import java.sql.SQLException;


public class MenuTechnicienController {
    private final MenuTechnicienView menuTechnicienView = new MenuTechnicienView();
    private final TicketController ticketController = new TicketController();
    private final CategorieController categorieController = new CategorieController();

    public MenuTechnicienController() throws SQLException {
    }

    public void menu(Utilisateur utilisateur) {
        boolean exit = false;
        while (!exit) {

            int choix = menuTechnicienView.menu(utilisateur);
            switch (choix) {
                case 1:
                    ticketController.listAllTickets();
                    break;
                case 2:
                    ticketController.displayTicketDetail(utilisateur);
                    break;
                case 3:
                    ticketController.takeTicket(utilisateur);
                    break;
                case 4:
                    ticketController.resoudreTicket(utilisateur);
                    break;
                case 5:
                    categorieController.affAll();
                    break;
                case 0:
                    exit = true;
            }

        }
    }
}
