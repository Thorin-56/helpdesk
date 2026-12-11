package view;

import model.Utilisateur;

public class MenuDemandeurView {
    private ConsoleView consoleView;

    public MenuDemandeurView(ConsoleView consoleView) {
        this.consoleView = consoleView;
    }

    public int menu(Utilisateur utilisateur){
        System.out.printf("===== Helpdesk TechNord – %s %s (%s) =====\n", utilisateur.getPrenom(), utilisateur.getNom(), utilisateur.getRole());
        System.out.println("1. Lister les tickets");
        System.out.println("2. Afficher le détail d'un ticket");
        System.out.println("3. Créer un nouveau ticket");
        System.out.println("4. Fermer un ticket");
        System.out.println("5. Confirmer la résolution d'un ticket");
        System.out.println("6. Tableau de bord");
        System.out.println("0. Tableau de bord");
        return consoleView.questionRetourneEntier("Votre choix : ");
    }
}
