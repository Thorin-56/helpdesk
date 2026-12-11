package view;

import model.Categorie;

import java.util.List;
import java.util.Scanner;

public class CategorieView {
    private final Scanner scan;

    public CategorieView(Scanner scan) {
        this.scan = scan;
    }

    public void displayCategories(List<Categorie> categories) {
        System.out.println("Catégories existantes : \n");
        for (Categorie categorie : categories) {
            System.out.println("[" + categorie.getId() + "] - " + categorie.getLibelle());
        }
    }

    public String addCategories() {
        System.out.print("Nom de la catégorie (enter pour annuler): ");
        return scan.nextLine();
    }

    public String removeCategories() {
        System.out.print("Nom de la catégorie a supprimer (enter pour annuler): ");
        return scan.nextLine();
    }
}
