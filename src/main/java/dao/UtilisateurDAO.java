package dao;

import model.Utilisateur;

import java.util.List;

public interface UtilisateurDAO {
    Utilisateur find(int id);
    Utilisateur findByEmail(String email);
    List<Utilisateur> findall();
    boolean add(Utilisateur utilisateur);
    boolean update(Utilisateur utilisateur);
    boolean delete(int id);
}
