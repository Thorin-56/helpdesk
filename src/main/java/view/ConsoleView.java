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
        return this.scan.nextLine().trim();
    }

    public String questionRetourneString(String s, int min) {
        String value = "";
        while (value.length() < min){
        System.out.print(s);
            value = scan.nextLine().trim();
            if (value.trim().isEmpty()){
                return "";
            }
            if (value.length() < min){
                message("Minimum " + min + " attendu ("+value.length()+"/"+min+")", "yellow");
            }
        }
        return value.trim();
    }

    public String questionRetourneString(String s, int min, int max) {
        if (min > max){
            throw new RuntimeException("min doit etre inferieur a max");
        }
        String value = "";
        while (value.length() < min || value.length() > max){
        System.out.print(s);
            value = scan.nextLine().trim();
            if (value.trim().isEmpty()){
                return "";
            }
            if (value.length() < min){
                message("Minimum " + min + " attendu ("+value.length()+"/"+min+")", "yellow");
            } else if (value.length() > max){
                message("Maximum " + max + " attendu ("+value.length()+"/"+max+")", "yellow");
            }
        }
        return value.trim();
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


    public void message(String s, String color) {
        setColor(color);
        System.out.println(s);
        setColor("reset");
    }

    public String connexion() {
        return questionRetourneString("Saisissez vôtre email : ");
    }

    public void accueilMessage(Utilisateur utilisateur, String titre, boolean showAccueilMessage) {
        String accueil;
        if (utilisateur != null) {
            accueil = "===== Helpdesk TechNord – " + utilisateur.getIdentity() + " (" + utilisateur.getRole() + ") =====";
        } else {
            accueil = "===== Helpdesk TechNord  =====";
        }

        if (showAccueilMessage) System.out.println("\n" + accueil);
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

    public void setColor(String color) {
        String ansiColor = switch (color) {
            case "red" -> "\u001B[31m";
            case "green" -> "\u001B[32m";
            case "yellow" -> "\u001B[33m";
            case "blue" -> "\u001B[34m";
            case "cyan" -> "\u001B[36m";
            default -> "\u001B[0m";
        };
        System.out.print(ansiColor);
    }

}
