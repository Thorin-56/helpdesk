package dao;

import model.StatutTicket;
import model.Ticket;

import java.util.List;

public interface TicketDAO {
    Ticket find(int id);
    List<Ticket> findAll();
    List<Ticket> findByStatut(StatutTicket statut);
    List<Ticket> findByDemandeur(int id);
    List<Ticket> findByDemandeurAndStatus(int id, StatutTicket statut);
    List<Ticket> findByTechnicienAndStatus(int id, StatutTicket statut);
    List<Ticket> findByTechnicien(int id);
    boolean add(Ticket ticket);
    boolean update(Ticket ticket);
    boolean delete(int id);
}
