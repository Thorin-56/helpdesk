package dao;

import model.StatutTicket;
import model.Ticket;
import model.Utilisateur;

import java.util.List;

public interface TicketDAO {
    Ticket find(int id);
    List<Ticket> findall();
    List<Ticket> findByStatus(StatutTicket statut);
    List<Ticket> findByDemandeur(int id);
    boolean add(Ticket ticket);
    boolean update(Ticket ticket);
    boolean delete(int id);
}
