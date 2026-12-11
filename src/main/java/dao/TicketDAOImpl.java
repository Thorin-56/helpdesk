package dao;

import model.Ticket;
import util.ConnectionFactory;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TicketDAOImpl implements TicketDAO {
    private final Connection connection;

    public TicketDAOImpl(Connection connection) throws SQLException {
        this.connection = ConnectionFactory.getInstance();
    }

    static public Ticket fromResultSet(ResultSet rs) throws SQLException {
        return new Ticket(
                rs.getInt("ticket.id_ticket"),
                rs.getString("ticket.title"),
                rs.getString("ticket.description"),
                rs.getString("ticket.priorite"),
                rs.getInt("ticket.status"),
                UtilisateurDAOImpl.fromResultSet(rs, "demandeur"),
                UtilisateurDAOImpl.fromResultSet(rs, "technicien"),
                CategorieDAOImpl.fromResultSet(rs),
                rs.getTimestamp("ticket.status").toLocalDateTime()
        );
    }

    @Override
    public Ticket find(int id) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement(
                    "SELECT * FROM ticket JOIN " +
                            "helpdesk.categorie c on c.id_categorie = ticket.id_categorie join " +
                            "helpdesk.utilisateur demandeur on demandeur.id_utilisateur = ticket.id_demandeur join " +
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
    public List<Ticket> findall() {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("SELECT * FROM ticket JOIN " +
                    "helpdesk.categorie c on c.id_categorie = ticket.id_categorie join " +
                    "helpdesk.utilisateur demandeur on demandeur.id_utilisateur = ticket.id_demandeur join " +
                    "helpdesk.utilisateur technicien on technicien.id_utilisateur = ticket.id_technicien");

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
            pst = connection.prepareStatement("INSERT INTO ticket (titre, description, priorite, statut, id_demandeur, id_technicien, id_categorie, date_creation, date_resolution, statut) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            pst.setString(1, ticket.getTitre());
            pst.setString(2, ticket.getDescription());
            pst.setString(3, ticket.getPriorite());
            pst.setString(4, ticket.getStatus());
            pst.setInt(5, ticket.getDemandeur().getId());
            pst.setInt(6, ticket.getTechnicien().getId());
            pst.setInt(7, ticket.getCategorie().getId());
            pst.setTimestamp(7, ticket.getDateCreation());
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
            pst = connection.prepareStatement("UPDATE ticket SET nom=?, prenom=?, email=?, role=?, actif=? WHERE id_ticket=?");
            pst.setString(1, ticket.getNom());
            pst.setString(2, ticket.getNom());
            pst.setString(3, ticket.getEmail());
            pst.setString(4, ticket.getRole());
            pst.setInt(5, ticket.getActif());
            pst.setInt(6, ticket.getId());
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
