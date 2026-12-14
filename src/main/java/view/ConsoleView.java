package view;

import model.Utilisateur;

import java.util.Scanner;

public class ConsoleView {
    private final Scanner scan;

    public ConsoleView(Scanner scanner) {
        this.scan = scanner;
    }

    // retoune un text
    public String questionRetourneString(String s) {
        System.out.print(s);
        return this.scan.nextLine().trim();
    }

    // retoune un text avec un minimum de charactère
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

    // retoune un text avec un minimum et un maximum de charactère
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

    // Retoun un entier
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

    // affiche un message
    public void message(String s) {
        System.out.println(s);
    }


    // affiche un message dans un couleur
    public void message(String s, String color) {
        setColor(color);
        System.out.println(s);
        setColor("reset");
    }

    // Affiche une en tête
    public void accueilMessage(Utilisateur utilisateur, String titre, boolean showAccueilMessage) {
        // text a afficher
        String accueil;
        if (utilisateur != null) {
            accueil = "===== Helpdesk TechNord – " + utilisateur.getIdentity() + " (" + utilisateur.getRole() + ") =====";
        } else {
            accueil = "===== Helpdesk TechNord  =====";
        }
        // Affiche l'entête (avec nom + prenom + role)
        if (showAccueilMessage) System.out.println("\n" + accueil);

        // affiche le titre avec la même margeur que l'entête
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

    // change la console de couleur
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
