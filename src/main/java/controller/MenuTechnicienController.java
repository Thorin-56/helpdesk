package controller;

import model.Utilisateur;
import view.ConsoleView;
import view.MenuDemandeurView;
import view.MenuTechnicienView;

import java.sql.SQLException;


public class MenuTechnicienController {
    private ConsoleView consoleView = new ConsoleView();
    private MenuTechnicienView menuTechnicienView = new MenuTechnicienView(consoleView);
    private TicketController ticketController = new TicketController();
    private CategorieController categorieController = new CategorieController();

    public MenuTechnicienController() throws SQLException {
    }

    public void menu(Utilisateur utilisateur) {
        boolean exit = false;
        while (!exit) {

            int choix = menuTechnicienView.menu();
            switch (choix) {
                case 1:
                    ticketController.listAllTickets();
                    break;
                case 2:
                    ticketController.displayTicketDetail();
                    break;
                case 3:
                    ticketController.takeTicket(utilisateur);
                    break;
                case 4:
                    ticketController.resoudreTicket();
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
