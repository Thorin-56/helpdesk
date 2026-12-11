package view;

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

    public int questionRetourneEntier(String s) {
        Integer reponse = null;
        while (reponse == null){
        System.out.print(s);
            if (scan.hasNextInt()){
                reponse = scan.nextInt();
            } else {
                scan.next();
            }
        }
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
