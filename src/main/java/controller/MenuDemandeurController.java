package controller;

import model.Utilisateur;
import view.ConsoleView;
import view.MenuDemandeurView;

import java.sql.SQLException;


public class MenuDemandeurController {
    private ConsoleView consoleView = new ConsoleView();
    private MenuDemandeurView vueDemandeur = new MenuDemandeurView(consoleView);
    private TicketController ticketController = new TicketController();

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
                    ticketController.displayTicketDetail();
                    break;
                case 3:
                    ticketController.createTicket(utilisateur);
                    break;
                case 4:
                    ticketController.cancelTicket();
                    break;
                case 5:
                    ticketController.closeTicket();
                    break;
                case 0:
                    exit = true;
            }

        }
    }
}
