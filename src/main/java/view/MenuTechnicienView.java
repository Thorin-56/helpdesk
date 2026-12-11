package view;

import java.util.Scanner;

public class MenuTechnicienView {
    private ConsoleView consoleView;


    public MenuTechnicienView(ConsoleView consoleView) {
        this.consoleView = consoleView;
    }
    public int menu() {
        System.out.println("1. Lister les tickets");
        System.out.println("2. Afficher le détail d'un ticket");
        System.out.println("3. Prendre en charge un ticket");
        System.out.println("4. Résoudre un ticket ");
        System.out.println("5. Catégories");
        System.out.println("6. Tableau de bord");
        System.out.println("0. Quitter");
        int res = consoleView.questionRetourneEntier("Choix : ");
        return res;
    }
}
