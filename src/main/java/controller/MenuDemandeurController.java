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

    public void menu(Utilisateur utilisateur){
        int choix = vueDemandeur.menu(utilisateur);
        switch (choix){
            case 1:
                ticketController.listAllTickets();
                break;
            case 2:
                ticketController.displayTicketDetail();
                break;


        }
    }
}
