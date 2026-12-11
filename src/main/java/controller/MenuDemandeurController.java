package controller;

import model.Utilisateur;
import view.MenuDemandeurView;

import java.sql.SQLException;


public class MenuDemandeurController {
    private final MenuDemandeurView vueDemandeur = new MenuDemandeurView();
    private final TicketController ticketController = new TicketController();

    public MenuDemandeurController() throws SQLException {
    }

    public void menu(Utilisateur utilisateur) {
        boolean exit = false;
        while (!exit) {

            int choix = vueDemandeur.menu(utilisateur);
            switch (choix) {
                case 1:
                    ticketController.listAllTicketsByDemandeur(utilisateur.getId());
                    break;
                case 2:
                    ticketController.displayTicketDetail(utilisateur);
                    break;
                case 3:
                    ticketController.createTicket(utilisateur);
                    break;
                case 4:
                    ticketController.cancelTicket(utilisateur);
                    break;
                case 5:
                    ticketController.closeTicket(utilisateur);
                    break;
                case 0:
                    exit = true;
            }

        }
    }
}
