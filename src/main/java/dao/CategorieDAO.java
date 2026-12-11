package dao;

import model.Categorie;
import model.Utilisateur;

import java.util.List;

public interface CategorieDAO {
    Categorie find(int id);

    List<Categorie> findall();
    Categorie findByLibelle(String libelle);

    boolean add(Categorie categorie);

    boolean update(Categorie categorie);

    boolean delete(int id);
}
