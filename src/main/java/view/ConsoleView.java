package view;

import java.util.Scanner;

public class ConsoleView {
    private Scanner scan;

    public ConsoleView() {
        this.scan = new Scanner(System.in);
    }

    public String questionRetourneString(String s) {
        System.out.print(s);
        String reponse = this.scan.nextLine();
        return reponse;
    }

    public int questionRetourneEntier(String s) {
        System.out.print(s);
        int reponse = this.scan.nextInt();
        scan.nextLine();
        return reponse;
    }

    public void message(String s) {
        System.out.println(s);
    }

    public String connexion(){
        return questionRetourneString("Saisissez vôtre email : ");
    }
}
