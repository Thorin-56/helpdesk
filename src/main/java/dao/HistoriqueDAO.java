package dao;

import model.Categorie;
import model.Historique;

import java.util.List;

public interface HistoriqueDAO {
    Historique find(int id);
    List<Historique> findall();
    List<Historique> findByTicket(int id);
    boolean add(Historique historique);
    boolean update(Historique historique);
    boolean delete(int id);
}
