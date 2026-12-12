package view;

import model.Utilisateur;

import java.util.Scanner;

public class ConsoleView {
    private final Scanner scan;

    public ConsoleView(Scanner scanner) {
        this.scan = scanner;
    }

    public String questionRetourneString(String s) {
        System.out.print(s);
        return this.scan.nextLine();
    }

    public Integer questionRetourneEntier(String s) {
        while (true) {
            System.out.print(s);
            String value = scan.nextLine();
            if (value.isEmpty()) {
                return null;
            }
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.println("Veuillez saisir un nombre entier.");
            }
        }
    }

    public void message(String s) {
        System.out.println(s);
    }

    public String connexion() {
        return questionRetourneString("Saisissez vôtre email : ");
    }

    public void accueilMessage(Utilisateur utilisateur, String titre, boolean showAccueilMessage) {
        String accueil = "===== Helpdesk TechNord – " + utilisateur.getIdentity() + " (" + utilisateur.getRole() + ") =====";
        if (showAccueilMessage) System.out.println("\n"+accueil);
        int lenghtEcart = accueil.length() - titre.length();
        if (lenghtEcart <= 1) {
            System.out.println(titre);
        } else {
            if (lenghtEcart % 2 == 1) {
                titre += " ";
                lenghtEcart -= 1;
            }
            String delimit = "=".repeat((lenghtEcart / 2) - 1);
            System.out.println(delimit + " " + titre + " " + delimit);
        }
    }
}
