package dao;

import model.Priorite;
import model.StatutTicket;
import model.Ticket;
import util.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketDAOImpl implements TicketDAO {
    private final Connection connection;

    public TicketDAOImpl() throws SQLException {
        this.connection = ConnectionFactory.getInstance();
    }

    static public Ticket fromResultSet(ResultSet rs) throws SQLException {
        return new Ticket(
                rs.getInt("ticket.id_ticket"),
                rs.getString("ticket.titre"),
                rs.getString("ticket.description"),
                Priorite.valueOf(rs.getString("ticket.priorite")),
                StatutTicket.valueOf(rs.getString("ticket.statut")),
                rs.getTimestamp("ticket.date_creation") != null ? rs.getTimestamp("ticket.date_creation").toLocalDateTime() : null,
                rs.getTimestamp("ticket.date_resolution") != null ? rs.getTimestamp("ticket.date_resolution").toLocalDateTime() : null,
                rs.getString("ticket.solution"),
                UtilisateurDAOImpl.fromResultSet(rs, "technicien"),
                UtilisateurDAOImpl.fromResultSet(rs, "demandeur"),
                CategorieDAOImpl.fromResultSet(rs)
        );
    }

    @Override
    public Ticket find(int id) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement(
                    "SELECT * FROM ticket JOIN " +
                            "helpdesk.categorie on categorie.id_categorie = ticket.id_categorie join " +
                            "helpdesk.utilisateur demandeur on demandeur.id_utilisateur = ticket.id_demandeur LEFT join " +
                            "helpdesk.utilisateur technicien on technicien.id_utilisateur = ticket.id_technicien WHERE ticket.id_ticket = ?");
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            if (!rs.next()) {
                return null;
            }
            Ticket t = TicketDAOImpl.fromResultSet(rs);
            pst.close();
            return t;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public List<Ticket> findAll() {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("SELECT * FROM ticket JOIN " +
                    "helpdesk.categorie on categorie.id_categorie = ticket.id_categorie join " +
                    "helpdesk.utilisateur demandeur on demandeur.id_utilisateur = ticket.id_demandeur LEFT join " +
                    "helpdesk.utilisateur technicien on technicien.id_utilisateur = ticket.id_technicien ORDER BY ticket.id_ticket");

            ResultSet rs = pst.executeQuery();
            List<Ticket> tickets = new ArrayList<>();
            while (rs.next()) {
                Ticket u = TicketDAOImpl.fromResultSet(rs);
                tickets.add(u);
            }
            pst.close();
            return tickets;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public List<Ticket> findByStatut(StatutTicket statut) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("SELECT * FROM ticket LEFT JOIN " +
                    "helpdesk.categorie on categorie.id_categorie = ticket.id_categorie LEFT join " +
                    "helpdesk.utilisateur demandeur on demandeur.id_utilisateur = ticket.id_demandeur LEFT join " +
                    "helpdesk.utilisateur technicien on technicien.id_utilisateur = ticket.id_technicien WHERE statut = ? ORDER BY ticket.id_ticket");
            pst.setString(1, statut.toString());
            ResultSet rs = pst.executeQuery();
            List<Ticket> tickets = new ArrayList<>();
            while (rs.next()) {
                Ticket u = TicketDAOImpl.fromResultSet(rs);
                tickets.add(u);
            }
            pst.close();
            return tickets;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public List<Ticket> findByDemandeur(int id) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("SELECT * FROM ticket LEFT JOIN " +
                    "helpdesk.categorie on categorie.id_categorie = ticket.id_categorie LEFT JOIN " +
                    "helpdesk.utilisateur demandeur on demandeur.id_utilisateur = ticket.id_demandeur LEFT JOIN " +
                    "helpdesk.utilisateur technicien on technicien.id_utilisateur = ticket.id_technicien WHERE demandeur.id_utilisateur = ? ORDER BY ticket.id_ticket");
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            List<Ticket> tickets = new ArrayList<>();
            while (rs.next()) {
                Ticket u = TicketDAOImpl.fromResultSet(rs);
                tickets.add(u);
            }
            pst.close();
            return tickets;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public List<Ticket> findByDemandeurAndStatus(int id, StatutTicket statut) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("SELECT * FROM ticket LEFT JOIN " +
                    "helpdesk.categorie on categorie.id_categorie = ticket.id_categorie LEFT JOIN " +
                    "helpdesk.utilisateur demandeur on demandeur.id_utilisateur = ticket.id_demandeur LEFT JOIN " +
                    "helpdesk.utilisateur technicien on technicien.id_utilisateur = ticket.id_technicien WHERE demandeur.id_utilisateur = ? AND ticket.statut = ? ORDER BY ticket.id_ticket");
            pst.setInt(1, id);
            pst.setString(2, statut.toString());
            ResultSet rs = pst.executeQuery();
            List<Ticket> tickets = new ArrayList<>();
            while (rs.next()) {
                Ticket u = TicketDAOImpl.fromResultSet(rs);
                tickets.add(u);
            }
            pst.close();
            return tickets;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public List<Ticket> findByTechnicienAndStatus(int id, StatutTicket statut) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("SELECT * FROM ticket LEFT JOIN " +
                    "helpdesk.categorie on categorie.id_categorie = ticket.id_categorie LEFT JOIN " +
                    "helpdesk.utilisateur demandeur on demandeur.id_utilisateur = ticket.id_demandeur LEFT JOIN " +
                    "helpdesk.utilisateur technicien on technicien.id_utilisateur = ticket.id_technicien WHERE technicien.id_utilisateur = ? AND ticket.statut = ? ORDER BY ticket.id_ticket");
            pst.setInt(1, id);
            pst.setString(2, statut.toString());
            ResultSet rs = pst.executeQuery();
            List<Ticket> tickets = new ArrayList<>();
            while (rs.next()) {
                Ticket u = TicketDAOImpl.fromResultSet(rs);
                tickets.add(u);
            }
            pst.close();
            return tickets;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public List<Ticket> findByTechnicien(int id) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("SELECT * FROM ticket LEFT JOIN " +
                    "helpdesk.categorie on categorie.id_categorie = ticket.id_categorie LEFT JOIN " +
                    "helpdesk.utilisateur demandeur on demandeur.id_utilisateur = ticket.id_demandeur LEFT JOIN " +
                    "helpdesk.utilisateur technicien on technicien.id_utilisateur = ticket.id_technicien WHERE technicien.id_utilisateur = ? ORDER BY ticket.id_ticket");
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            List<Ticket> tickets = new ArrayList<>();
            while (rs.next()) {
                Ticket u = TicketDAOImpl.fromResultSet(rs);
                tickets.add(u);
            }
            pst.close();
            return tickets;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public boolean add(Ticket ticket) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("INSERT INTO ticket (titre, description, priorite, statut, id_demandeur, id_categorie, date_creation) VALUES (?, ?, ?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            pst.setString(1, ticket.getTitre());
            pst.setString(2, ticket.getDescription());
            pst.setString(3, ticket.getPriorite().toString());
            pst.setString(4, ticket.getStatut().toString());
            pst.setInt(5, ticket.getDemandeur().getId());
            pst.setInt(6, ticket.getCategorie().getId());
            pst.setTimestamp(7, Timestamp.valueOf(ticket.getDate_creation()));

            int row = pst.executeUpdate();
            ResultSet generatedKeys = pst.getGeneratedKeys();
            generatedKeys.next();
            ticket.setId(generatedKeys.getInt(1));
            pst.close();
            return row > 0;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public boolean update(Ticket ticket) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("UPDATE ticket SET titre=?, description=?, priorite=?, statut=?, id_demandeur=?, id_technicien=?, id_categorie=?, date_creation=?, date_resolution=?, solution=? WHERE id_ticket=?");
            pst.setString(1, ticket.getTitre());
            pst.setString(2, ticket.getDescription());
            pst.setString(3, ticket.getPriorite().toString());
            pst.setString(4, ticket.getStatut().toString());
            pst.setInt(5, ticket.getDemandeur().getId());
            if (ticket.getTechnicien() != null) {
                pst.setInt(6, ticket.getTechnicien().getId());
            } else {
                pst.setNull(6, Types.INTEGER);
            }
            pst.setInt(7, ticket.getCategorie().getId());
            pst.setTimestamp(8, Timestamp.valueOf(ticket.getDate_creation()));
            if (ticket.getDate_resolutuon() != null) {
                pst.setTimestamp(9, Timestamp.valueOf(ticket.getDate_resolutuon()));
            } else {
                pst.setNull(9, Types.TIMESTAMP);
            }
            pst.setString(10, ticket.getSolution());

            pst.setInt(11, ticket.getId());
            int row = pst.executeUpdate();
            pst.close();
            return row > 0;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public boolean delete(int id) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("DELETE FROM ticket WHERE id_ticket=?");
            pst.setInt(1, id);
            int row = pst.executeUpdate();
            pst.close();
            return row > 0;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }
}
