package dao;

import model.Categorie;
import util.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategorieDAOImpl implements CategorieDAO {
    private final Connection connection;

    public CategorieDAOImpl() throws SQLException {
        this.connection = ConnectionFactory.getInstance();
    }

    static public Categorie fromResultSet(ResultSet rs) throws SQLException {
        return new Categorie(
                rs.getInt("categorie.id_categorie"),
                rs.getString("categorie.libelle")
        );
    }

    @Override
    public Categorie find(int id) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("SELECT * FROM categorie WHERE categorie.id_categorie = ?");
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            if (!rs.next()) {
                return null;
            }
            Categorie c = CategorieDAOImpl.fromResultSet(rs);
            pst.close();
            return c;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public List<Categorie> findall() {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("SELECT * FROM categorie");
            ResultSet rs = pst.executeQuery();
            List<Categorie> categories = new ArrayList<>();
            while (rs.next()) {
                Categorie c = CategorieDAOImpl.fromResultSet(rs);
                categories.add(c);
            }
            pst.close();
            return categories;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public Categorie findByLibelle(String libelle) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("SELECT * FROM categorie WHERE libelle like ?");
            pst.setString(1, libelle);
            ResultSet rs = pst.executeQuery();
            List<Categorie> categories = new ArrayList<>();
            if (!rs.next()) {
                return null;
            }
            Categorie c = CategorieDAOImpl.fromResultSet(rs);
            pst.close();
            return c;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public boolean add(Categorie categorie) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("INSERT INTO categorie (libelle) VALUES (?)", Statement.RETURN_GENERATED_KEYS);
            pst.setString(1, categorie.getLibelle());
            int row = pst.executeUpdate();
            ResultSet generatedKeys = pst.getGeneratedKeys();
            generatedKeys.next();
            categorie.setId(generatedKeys.getInt(1));
            pst.close();
            return row > 0;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }

    @Override
    public boolean update(Categorie categorie) {
        PreparedStatement pst;
        try {
            pst = connection.prepareStatement("UPDATE categorie SET libelle=? WHERE id_categorie=?");
            pst.setString(1, categorie.getLibelle());
            pst.setInt(2, categorie.getId());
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
            pst = connection.prepareStatement("DELETE FROM categorie WHERE id_categorie=?");
            pst.setInt(1, id);
            int row = pst.executeUpdate();
            pst.close();
            return row > 0;

        } catch (SQLException error) {
            throw new RuntimeException(error);
        }
    }
}
