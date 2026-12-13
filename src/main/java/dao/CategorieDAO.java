package dao;

import model.Categorie;

import java.util.List;

public interface CategorieDAO {
    Categorie find(int id);

    List<Categorie> findAll();
    Categorie findByLibelle(String libelle);

    boolean add(Categorie categorie);

    boolean update(Categorie categorie);

    boolean delete(int id);
}
