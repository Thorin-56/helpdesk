package dao;

import model.Historique;
import model.StatutTicket;
import util.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HistoriqueDAOImpl implements HistoriqueDAO {
    private final Connection connection;

    public HistoriqueDAOImpl() throws SQLException {
        this.connection = ConnectionFactory.getInstance();
    }

    static public Historique fromResultSet(ResultSet rs, String table_name) throws SQLException {
        return new Historique(
                rs.getInt(table_name + ".id_historique"),
                rs.getString("historique.ancien_statut") == null ? null : StatutTicket.valueOf(rs.getString("historique.ancien_statut")),
                rs.getString("historique.nouveau_statut") == null ? null : StatutTicket.valueOf(rs.getString("historique.nouveau_statut")),
                rs.getTimestamp(table_name + ".date_action").toLocalDateTime(),
                UtilisateurDAOImpl.fromResultSet(rs),
                TicketDAOImpl.fromResultSet(rs)
        );
    }

    static public Historique fromResultSet(ResultSet rs) throws SQLException {
        return new Historique(
                rs.getInt("historique.id_historique"),
                rs.getString("historique.ancien_statut") == null ? null : StatutTicket.valueOf(rs.getString("historique.ancien_statut")),
                rs.getString("historique.nouveau_statut") == null ? null : StatutTicket.valueOf(rs.getString("historique.nouveau_statut")),
                rs.getTimestamp("historique.date_action").toLocalDateTime(),
                UtilisateurDAOImpl.fromResultSet(rs),
                TicketDAOImpl.fromResultSet(rs)
        );
    }

    @Override
    public Historique find(int id) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("SELECT * FROM historique JOIN " +
                    "helpdesk.ticket on ticket.id_ticket = historique.id_ticket JOIN " +
                    "helpdesk.utilisateur demandeur on demandeur.id_utilisateur = ticket.id_demandeur join " +
                    "helpdesk.utilisateur technicien on technicien.id_utilisateur = ticket.id_technicien join " +
                    "helpdesk.utilisateur on utilisateur.id_utilisateur = historique.id_auteur WHERE historique.id_historique = ?");
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            if (!rs.next()) {
                return null;
            }

            Historique h = HistoriqueDAOImpl.fromResultSet(rs);
            pst.close();
            return h;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public List<Historique> findall() {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("SELECT * FROM historique JOIN " +
                    "helpdesk.ticket on ticket.id_ticket = historique.id_ticket JOIN " +
                    "helpdesk.utilisateur demandeur on demandeur.id_utilisateur = ticket.id_demandeur join " +
                    "helpdesk.utilisateur technicien on technicien.id_utilisateur = ticket.id_technicien join " +
                    "helpdesk.categorie on categorie.id_categorie = ticket.id_categorie join " +
                    "helpdesk.utilisateur on utilisateur.id_utilisateur = historique.id_auteur");

            ResultSet rs = pst.executeQuery();
            List<Historique> historiques = new ArrayList<>();
            while (rs.next()) {
                Historique h = HistoriqueDAOImpl.fromResultSet(rs);
                historiques.add(h);
            }
            pst.close();
            return historiques;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public List<Historique> findByTicket(int id) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("SELECT * FROM historique JOIN " +
                    "helpdesk.ticket on ticket.id_ticket = historique.id_ticket JOIN " +
                    "helpdesk.utilisateur demandeur on demandeur.id_utilisateur = ticket.id_demandeur join " +
                    "helpdesk.utilisateur technicien on technicien.id_utilisateur = ticket.id_technicien join " +
                    "helpdesk.categorie on categorie.id_categorie = ticket.id_categorie join " +
                    "helpdesk.utilisateur on utilisateur.id_utilisateur = historique.id_auteur WHERE historique.id_ticket = ?");
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            List<Historique> historiques = new ArrayList<>();
            while (rs.next()) {
                Historique h = HistoriqueDAOImpl.fromResultSet(rs);
                historiques.add(h);
            }
            pst.close();
            return historiques;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public boolean add(Historique historique) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("INSERT INTO historique (id_ticket, id_auteur, ancien_statut, nouveau_statut, date_action) VALUES (?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            pst.setInt(1, historique.getTicket().getId());
            pst.setInt(2, historique.getAuteur().getId());
            pst.setString(3, historique.getAncien_statut() == null ? null : historique.getAncien_statut().toString());
            pst.setString(4, historique.getNouveau_statut() == null ? null : historique.getNouveau_statut().toString());
            pst.setTimestamp(5, Timestamp.valueOf(historique.getDate_action()));
            int row = pst.executeUpdate();
            ResultSet generatedKeys = pst.getGeneratedKeys();
            generatedKeys.next();
            historique.setId(generatedKeys.getInt(1));
            pst.close();
            return row > 0;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public boolean update(Historique historique) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("UPDATE historique SET id_ticket=?, id_auteur=?, ancien_statut=?, nouveau_statut=?, date_action=? WHERE id_historique=?");
            pst.setInt(1, historique.getTicket().getId());
            pst.setInt(2, historique.getAuteur().getId());
            pst.setString(3, historique.getAncien_statut().toString());
            pst.setString(4, historique.getNouveau_statut().toString());
            pst.setTimestamp(5, Timestamp.valueOf(historique.getDate_action()));
            pst.setInt(6, historique.getId());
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
            pst = connection.prepareStatement("DELETE FROM historique WHERE id_historique=?");
            pst.setInt(1, id);
            int row = pst.executeUpdate();
            pst.close();
            return row > 0;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }
}
