package dao;

import model.Categorie;
import model.Utilisateur;

import java.util.List;

public interface CategorieDAO {
    Utilisateur find(int id);

    List<Utilisateur> findall();

    boolean add(Categorie categorie);

    boolean update(Categorie categorie);

    boolean delete(int id);
}
