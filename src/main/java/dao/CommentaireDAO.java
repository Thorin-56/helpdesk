package dao;

import model.Commentaire;

import java.util.List;

public interface CommentaireDAO {
    Commentaire find(int id);

    List<Commentaire> findAll();
    List<Commentaire> findByAuteur(int id);
    List<Commentaire> findByTicket(int id);

    boolean add(Commentaire commentaire);
    boolean update(Commentaire commentaire);
    boolean delete(int id);
}
