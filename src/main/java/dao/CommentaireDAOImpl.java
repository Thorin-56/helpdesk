package dao;

import model.Commentaire;
import util.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CommentaireDAOImpl implements CommentaireDAO {
    private final Connection connection;

    public CommentaireDAOImpl() throws SQLException {
        this.connection = ConnectionFactory.getInstance();
    }

    static public Commentaire fromResultSet(ResultSet rs) throws SQLException {
        return new Commentaire(
                rs.getInt("commentaire.id_commentaire"),
                TicketDAOImpl.fromResultSet(rs),
                UtilisateurDAOImpl.fromResultSet(rs, "auteur"),
                rs.getString("commentaire.text"),
                rs.getTimestamp("commentaire.date_commentaire").toLocalDateTime()
        );
    }

    @Override
    public Commentaire find(int id) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("SELECT * FROM commentaire WHERE commentaire.id_commentaire = ?");
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            if (!rs.next()) {
                return null;
            }
            Commentaire c = CommentaireDAOImpl.fromResultSet(rs);
            pst.close();
            return c;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public List<Commentaire> findAll() {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("SELECT * FROM commentaire JOIN " +
                    "helpdesk.ticket on commentaire.id_ticket = ticket.id_ticket JOIN " +
                    "helpdesk.categorie on categorie.id_categorie = ticket.id_categorie JOIN " +
                    "helpdesk.utilisateur demandeur on demandeur.id_utilisateur = ticket.id_demandeur JOIN " +
                    "helpdesk.utilisateur technicien on technicien.id_utilisateur = ticket.id_technicien JOIN " +
                    "helpdesk.utilisateur auteur on auteur.id_utilisateur = commentaire.id_auteur " +
                    "ORDER BY id_commentaire");
            ResultSet rs = pst.executeQuery();
            List<Commentaire> commentaires = new ArrayList<>();
            while (rs.next()) {
                Commentaire c = CommentaireDAOImpl.fromResultSet(rs);
                commentaires.add(c);
            }
            pst.close();
            return commentaires;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public List<Commentaire> findByAuteur(int id) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("SELECT * FROM commentaire JOIN " +
                    "helpdesk.ticket on commentaire.id_ticket = ticket.id_ticket JOIN " +
                    "helpdesk.categorie on categorie.id_categorie = ticket.id_categorie JOIN " +
                    "helpdesk.utilisateur demandeur on demandeur.id_utilisateur = ticket.id_demandeur JOIN " +
                    "helpdesk.utilisateur technicien on technicien.id_utilisateur = ticket.id_technicien JOIN " +
                    "helpdesk.utilisateur auteur on auteur.id_utilisateur = commentaire.id_auteur WHERE commentaire.id_auteur = ? ORDER BY id_commentaire");
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            List<Commentaire> commentaires = new ArrayList<>();
            while (rs.next()) {
                Commentaire c = CommentaireDAOImpl.fromResultSet(rs);
                commentaires.add(c);
            }
            pst.close();
            return commentaires;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public List<Commentaire> findByTicket(int id) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("SELECT * FROM commentaire JOIN " +
                    "helpdesk.ticket on commentaire.id_ticket = ticket.id_ticket JOIN " +
                    "helpdesk.categorie on categorie.id_categorie = ticket.id_categorie JOIN " +
                    "helpdesk.utilisateur demandeur on demandeur.id_utilisateur = ticket.id_demandeur JOIN " +
                    "helpdesk.utilisateur technicien on technicien.id_utilisateur = ticket.id_technicien JOIN " +
                    "helpdesk.utilisateur auteur on auteur.id_utilisateur = commentaire.id_auteur WHERE commentaire.id_ticket = ? ORDER BY id_commentaire");
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            List<Commentaire> commentaires = new ArrayList<>();
            while (rs.next()) {
                Commentaire c = CommentaireDAOImpl.fromResultSet(rs);
                commentaires.add(c);
            }
            pst.close();
            return commentaires;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public boolean add(Commentaire commentaire) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("INSERT INTO commentaire (id_ticket, id_auteur, text, date_commentaire) VALUES (?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            pst.setInt(1, commentaire.getTicket().getId());
            pst.setInt(2, commentaire.getAuteur().getId());
            pst.setString(3, commentaire.getText());
            pst.setTimestamp(4, Timestamp.valueOf(commentaire.getDateCommentaire()));
            int row = pst.executeUpdate();
            ResultSet generatedKeys = pst.getGeneratedKeys();
            generatedKeys.next();
            commentaire.setId(generatedKeys.getInt(1));
            pst.close();
            return row > 0;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public boolean update(Commentaire commentaire) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("UPDATE commentaire SET id_ticket=?, id_auteur=?, text=?, date_commentaire=? WHERE id_commentaire=?");
            pst.setInt(1, commentaire.getTicket().getId());
            pst.setInt(2, commentaire.getAuteur().getId());
            pst.setString(3, commentaire.getText());
            pst.setTimestamp(4, Timestamp.valueOf(commentaire.getDateCommentaire()));
            pst.setInt(5, commentaire.getId());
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
            pst = connection.prepareStatement("DELETE FROM commentaire WHERE id_commentaire=?");
            pst.setInt(1, id);
            int row = pst.executeUpdate();
            pst.close();
            return row > 0;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }
}
