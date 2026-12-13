package controller;

import dao.UtilisateurDAO;
import dao.UtilisateurDAOImpl;
import model.Role;
import model.Utilisateur;
import org.apache.commons.codec.digest.Crypt;
import util.ConsoleFactory;
import view.ConsoleView;

import java.sql.SQLException;

public class ConnexionController {
    private final UtilisateurDAO utilisateurDao = new UtilisateurDAOImpl();
    private final ConsoleView consoleView = ConsoleFactory.getInstance();

    public ConnexionController() throws SQLException {
    }

    public Utilisateur connexion() {

        String email;
        Utilisateur utilisateur = null;

        // Demander l'email
        while (utilisateur == null || utilisateur.getActif() == 0) {
            email = consoleView.connexion();
            utilisateur = utilisateurDao.findByEmail(email);

            if (utilisateur != null && utilisateur.getActif() == 0) {
                consoleView.message("Ce compte est inactif", "yellow");
            }
            if (email.isEmpty() || email.equalsIgnoreCase("exit")) {
                String exit = consoleView.questionRetourneString("Quitter (y/n)[y] : ");
                if (exit.equalsIgnoreCase("y") || exit.isEmpty()) return null;
            } else if (utilisateur == null) {
                consoleView.message("Cet email n'existe pas", "yellow");
            }
        }

        boolean password_verify = false;

        // Deamnder le mot de passe
        while (!password_verify) {
            String password = consoleView.questionRetourneString("Votre mot de passe : ");

            if (password.isEmpty()) {
                String exit = consoleView.questionRetourneString("Quitter (y/n)[y] : ");
                if (exit.equalsIgnoreCase("y") || exit.isEmpty()) return null;
            } else {
                password_verify = utilisateur.verifyPassword(password);
                if (!password_verify) {
                    consoleView.message("Mot de passe incorrecte", "yellow");
                }
            }
        }

        consoleView.message("Vous êtes connecté", "green");
        return utilisateur;
    }

    public Utilisateur inscription() {
        String nom = "";
        String prenom = "";
        String email = "";
        String role = "";
        String password = "";
        String password_confirm;

        String new_nom;
        String new_prenom;
        String new_email;
        String new_role;

        boolean email_valide;
        boolean role_valide;
        boolean password_valide;
        boolean valide = false;

        while (!valide) {
            new_nom = consoleView.questionRetourneString("Votre nom [" + nom + "] : ", 5);
            new_prenom = consoleView.questionRetourneString("Votre prenom [" + prenom + "] : ", 5);
            new_email = consoleView.questionRetourneString("Votre email [" + email + "] : ", 5);
            new_role = consoleView.questionRetourneString("Votre role [" + role + "] : ");
            password = consoleView.questionRetourneString("Votre mot de passe : ", 5);
            password_confirm = consoleView.questionRetourneString("Confirmez votre mot de passe : ", 5);

            nom = new_nom.isEmpty() ? nom : new_nom;
            prenom = new_prenom.isEmpty() ? prenom : new_prenom;
            email = new_email.isEmpty() ? email : new_email;
            role = new_role.isEmpty() ? role : new_role;

            if (nom.isEmpty() || prenom.isEmpty() || email.isEmpty() || role.isEmpty() || password.isEmpty()) {
                String exit = consoleView.questionRetourneString("Voulez vous annuler l'inscription (y/n)[y] : ");
                if (exit.equals("y") || exit.isEmpty()) {
                    consoleView.message("Inscription annulé", "blue");
                    return null;
                }
            }

            if (nom.isEmpty()) consoleView.message("Nom requis", "yellow");
            if (prenom.isEmpty()) consoleView.message("Prenom requis", "yellow");


            // Vérifie l'email
            email_valide = false;
            if (email.isEmpty()){
                consoleView.message("Email requis", "yellow");
            } else if (utilisateurDao.findByEmail(email) != null) {
                consoleView.message("Un compte est déjà associé a cet email", "yellow");
            } else {
                email_valide = true;
            }

            // Vérifie le role
            role_valide = false;
            if (role.isEmpty()) {
                consoleView.message("Role requis", "yellow");
            } else {
                for (Role i : Role.values()) {
                    if (i.toString().equals(role)) {
                        role_valide = true;
                        break;
                    }
                }
                if (!role_valide) {
                    consoleView.message("Role Invalide !", "yellow");
                }
            }
            if (!role_valide) {
                for (Role i : Role.values()) {
                    System.out.println(i.toString());
                }
            }

            // vérifie le mot de passe
            password_valide = false;
            if (password.isEmpty()) {
                consoleView.message("Mot de passe requis !", "yellow");
            } else if (password_confirm.isEmpty()) {
                consoleView.message("Confirmation du mot de passe requis !", "yellow");
            } else if (!password.equals(password_confirm)) {
                consoleView.message("Le mot de passe de confirmation est différent", "yellow");
            } else {
                password_valide = true;
            }

            valide = !nom.isEmpty() && !prenom.isEmpty() && email_valide && role_valide && password_valide;

        }

        boolean userCree = utilisateurDao.add(new Utilisateur(nom, prenom, email, Crypt.crypt(password), Role.valueOf(role), 1));
        if (userCree){
            consoleView.message("Inscription Réussis", "green");
            return utilisateurDao.findByEmail(email);
        } else {
            consoleView.message("L'inscription n'a pas abouti", "red");
            return null;
        }
    }
}