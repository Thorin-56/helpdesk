package dao;

import model.Role;
import model.Utilisateur;
import util.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UtilisateurDAOImpl implements UtilisateurDAO {
    private final Connection connection;

    public UtilisateurDAOImpl() throws SQLException {
        this.connection = ConnectionFactory.getInstance();
    }

    static public Utilisateur fromResultSet(ResultSet rs, String table_name) throws SQLException {
        try {
            return new Utilisateur(
                    rs.getInt(table_name + ".id_utilisateur"),
                    rs.getString(table_name + ".nom"),
                    rs.getString(table_name + ".prenom"),
                    rs.getString(table_name + ".email"),
                    rs.getString(table_name + ".password_hash"),
                    Role.valueOf(rs.getString(table_name + ".role")),
                    rs.getInt(table_name + ".actif")
            );
        } catch (NullPointerException r){
            return null;
        }
    }

    static public Utilisateur fromResultSet(ResultSet rs) throws SQLException {
        return new Utilisateur(
                rs.getInt("utilisateur.id_utilisateur"),
                rs.getString("utilisateur.nom"),
                rs.getString("utilisateur.prenom"),
                rs.getString("utilisateur.email"),
                rs.getString("utilisateur.password_hash"),
                Role.valueOf(rs.getString("utilisateur.role")),
                rs.getInt("utilisateur.actif")
        );
    }

    @Override
    public Utilisateur find(int id) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("SELECT * FROM utilisateur WHERE utilisateur.id_utilisateur = ?");
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            if (!rs.next()) {
                return null;
            }
            Utilisateur u = UtilisateurDAOImpl.fromResultSet(rs);
            pst.close();
            return u;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public Utilisateur findByEmail(String email) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("SELECT * FROM utilisateur WHERE utilisateur.email = ?");
            pst.setString(1,email);
            ResultSet rs = pst.executeQuery();
            if (!rs.next()) {
                return null;
            }
            Utilisateur u = UtilisateurDAOImpl.fromResultSet(rs);
            pst.close();
            return u;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public List<Utilisateur> findall() {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("SELECT * FROM utilisateur ORDER BY utilisateur.id_utilisateur");
            ResultSet rs = pst.executeQuery();
            List<Utilisateur> utilisateurs = new ArrayList<>();
            while (rs.next()) {
                Utilisateur u = UtilisateurDAOImpl.fromResultSet(rs);
                utilisateurs.add(u);
            }
            pst.close();
            return utilisateurs;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public boolean add(Utilisateur utilisateur) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("INSERT INTO utilisateur (nom, prenom, email, password_hash, role, actif) VALUES (?, ?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            pst.setString(1, utilisateur.getNom());
            pst.setString(2, utilisateur.getPrenom());
            pst.setString(3, utilisateur.getEmail());
            pst.setString(4, utilisateur.getPassword());
            pst.setString(5, utilisateur.getRole().toString());
            pst.setInt(6, utilisateur.getActif());
            int row = pst.executeUpdate();
            ResultSet generatedKeys = pst.getGeneratedKeys();
            generatedKeys.next();
            utilisateur.setId(generatedKeys.getInt(1));
            pst.close();
            return row > 0;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public boolean update(Utilisateur utilisateur) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("UPDATE utilisateur SET nom=?, prenom=?, email=?, password_hash=?, role=?, actif=? WHERE id_utilisateur=?");
            pst.setString(1, utilisateur.getNom());
            pst.setString(2, utilisateur.getPrenom());
            pst.setString(3, utilisateur.getEmail());
            pst.setString(4, utilisateur.getPassword());
            pst.setString(5, utilisateur.getRole().toString());
            pst.setInt(6, utilisateur.getActif());
            pst.setInt(7, utilisateur.getId());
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
            pst = connection.prepareStatement("DELETE FROM utilisateur WHERE id_utilisateur=?");
            pst.setInt(1, id);
            int row = pst.executeUpdate();
            pst.close();
            return row > 0;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }
}
