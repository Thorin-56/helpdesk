package view;


import model.Categorie;
import model.Utilisateur;
import util.ConsoleFactory;

import java.sql.SQLException;
import java.time.Duration;
import java.util.List;

public class TableauDeBordView {
    private final ConsoleView consoleView = ConsoleFactory.getInstance();

    public TableauDeBordView() throws SQLException {
    }

    // Affiche le tableau de bord des technicien
    public void tableauDeBordTechnicien(Utilisateur utilisateur, List<Categorie> categories, int[] globalTicketsStatut, int[] nbrGlobalTicketParCategorie, long globalTempsMoyenDeResolution, int[] ticketsStatut, int[] nbrTicketParCategorie, long tempsMoyenDeResolution) {
        System.out.println();
        consoleView.setColor("blue");
        consoleView.accueilMessage(utilisateur, "Statistique Global", false);
        consoleView.setColor("cyan");
        System.out.println();
        System.out.printf("Tickets Nouveau           : %s\n", globalTicketsStatut[0]);
        System.out.printf("Tickets En cours          : %s\n", globalTicketsStatut[1]);
        System.out.printf("Tickets Résolut           : %s\n", globalTicketsStatut[2]);
        System.out.printf("Tickets Fermé             : %s\n", globalTicketsStatut[3]);
        System.out.printf("Tickets Annulé            : %s\n", globalTicketsStatut[4]);
        System.out.printf("Temps moyen de résolution : %s\n",
                Duration.ofSeconds(globalTempsMoyenDeResolution)
                        .toString()
                        .substring(2)
                        .replaceAll("(\\d[HMS])(?!$)", "$1 ")
                        .toLowerCase());
        System.out.println();
        for (int i = 0; i < nbrGlobalTicketParCategorie.length; i++) {
            System.out.printf("%-25s : %s\n", categories.get(i).getLibelle(), nbrGlobalTicketParCategorie[i]);
        }

        System.out.println();
        consoleView.setColor("blue");
        consoleView.accueilMessage(utilisateur, "Statistique Personnel", false);
        consoleView.setColor("reset");
        consoleView.setColor("cyan");
        System.out.println();
        System.out.printf("Tickets En cours          : %s\n", ticketsStatut[0]);
        System.out.printf("Tickets Résoluts          : %s\n", ticketsStatut[1]);
        System.out.printf("Tickets Fermés            : %s\n", ticketsStatut[2]);
        System.out.printf("Temps moyen de résolution : %s\n",
                Duration.ofSeconds(tempsMoyenDeResolution)
                        .toString()
                        .substring(2)
                        .replaceAll("(\\d[HMS])(?!$)", "$1 ")
                        .toLowerCase());
        System.out.println();
        for (int i = 0; i < nbrTicketParCategorie.length; i++) {
            System.out.printf("%-25s : %s\n", categories.get(i).getLibelle(), nbrTicketParCategorie[i]);
        }
        consoleView.setColor("reset");
    }

    // Affiche le tableau de bord des Demandeur
    public void tableauDeBordDemandeur(Utilisateur utilisateur, List<Categorie> categories, int[] ticketsStatut, int[] nbrTicketParCategorie, long tempsMoyenDeResolution) {

        System.out.println();
        consoleView.setColor("blue");
        consoleView.accueilMessage(utilisateur, "Statistique Personnel", false);
        consoleView.setColor("reset");
        System.out.println();
        consoleView.setColor("cyan");
        System.out.printf("Tickets Nouveaux          : %s\n", ticketsStatut[0]);
        System.out.printf("Tickets En cours          : %s\n", ticketsStatut[1]);
        System.out.printf("Tickets Résoluts          : %s\n", ticketsStatut[2]);
        System.out.printf("Tickets Fermés            : %s\n", ticketsStatut[3]);
        System.out.printf("Tickets Annulés           : %s\n", ticketsStatut[4]);
        System.out.printf("Temps moyen de résolution : %s\n",
                Duration.ofSeconds(tempsMoyenDeResolution)
                        .toString()
                        .substring(2)
                        .replaceAll("(\\d[HMS])(?!$)", "$1 ")
                        .toLowerCase());
        System.out.println();
        for (int i = 0; i < nbrTicketParCategorie.length; i++) {
            System.out.printf("%-25s : %s\n", categories.get(i).getLibelle(), nbrTicketParCategorie[i]);
        }
        consoleView.setColor("reset");
    }

}
