package view;

import model.Categorie;
import model.Ticket;

import java.util.List;
import java.util.Scanner;

public class TicketView {
    private ConsoleView consoleView;

    public TicketView(ConsoleView consoleView) {
        this.consoleView = consoleView;
    }

    public String[] addTicket(){
        String titre = consoleView.questionRetourneString("Titre du ticket : ");
        String description = consoleView.questionRetourneString("Description du ticket : ");
        String categorie = consoleView.questionRetourneString("Catégorie du ticket : ");
        String priorite = consoleView.questionRetourneString("Priorité du ticket [BASSE/NORMALE/HAUTE] : ");
        String[] result = {titre, description, categorie, priorite};
        return result;
    }

    public void displayTickets(List<Ticket> tickets){
        System.out.println("Catégories existantes : \n");
        for (Ticket ticket : tickets) {
            System.out.printf("Ticket[%s] : %s \n descipription : \n %s");
        }
    }

}
