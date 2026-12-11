package controller;


import jdk.jshell.execution.Util;
import model.Ticket;
import model.Utilisateur;
import view.ConsoleView;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MenuTechnicienController {
        private List<Utilisateur> ticket;
        private Scanner scan;
        private Saisie saisie;
    public void listerTickets() {
        this.ticket = new ArrayList<>();
        this.scan = new Scanner(System.in);
        this.saisie = new Saisie(scan);
    }

    public void afficherDetailsTickets() {
        Ticket ticket = null;

        String ticket = saisie.questionRetourneString("Quel est le nom du ticket : ")
    }

    public void prendreChargeTickets() {

    }

    public void resoudreTickets() {

    }

}
