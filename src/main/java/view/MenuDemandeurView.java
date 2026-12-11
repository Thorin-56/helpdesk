package view;

import model.Utilisateur;
import util.ConsoleFactory;

import java.sql.SQLException;

public class MenuDemandeurView {
    private final ConsoleView consoleView;

    public MenuDemandeurView() throws SQLException {
        this.consoleView = ConsoleFactory.getInstance();
    }

    public int menu(Utilisateur utilisateur){
        System.out.printf("===== Helpdesk TechNord – %s %s (%s) =====\n", utilisateur.getPrenom(), utilisateur.getNom(), utilisateur.getRole());
        System.out.println("1. Lister les tickets");
        System.out.println("2. Afficher le détail d'un ticket");
        System.out.println("3. Créer un nouveau ticket");
        System.out.println("4. Annuler un ticket");
        System.out.println("5. Fermer un ticket résolu");
        System.out.println("6. Tableau de bord");
        System.out.println("0. Quitter");
        return consoleView.questionRetourneEntier("Votre choix : ");
    }
}
