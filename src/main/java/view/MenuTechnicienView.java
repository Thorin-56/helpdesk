package view;

import java.util.Scanner;

public class MenuTechnicienView {
    private Scanner scan;

    public MenuTechnicienView(Scanner scan) {
        this.scan = scan;
    }
    public int afficherTableau() {
        System.out.println("1.Lister les tickets");
        System.out.println("2.Afficher le détail d'un ticket");
        System.out.println("3.Afficher le détail d'un ticket");
        System.out.println("4. Résoudre un ticket ");
        System.out.print("5. Catégories");
        System.out.print("6. Tableau de bord");
        System.out.print("7. Quitter");
        int res = this.scan.nextInt();
        this.scan.nextLine();
        return res;
    }
}
