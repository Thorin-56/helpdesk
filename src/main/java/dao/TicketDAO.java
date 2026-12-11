package dao;

import model.Ticket;
import model.Utilisateur;

import java.util.List;

public interface TicketDAO {
    Ticket find(int id);
    List<Ticket> findall();
    boolean add(Ticket ticket);
    boolean update(Ticket ticket);
    boolean delete(int id);
}
