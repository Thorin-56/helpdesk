package view;

import java.util.Scanner;

public class ConsoleView {
    private Scanner scan;

    public ConsoleView(Scanner scan) {
        this.scan = scan;
    }

    public String questionRetourneString(String s) {
        System.out.println(s);
        String reponse = this.scan.nextLine();
        return reponse;
    }

    public void message(String s) {
        System.out.println(s);
    }

    public String connexion(){
        return questionRetourneString("Saisissez vôtre email : ");
    }
}
