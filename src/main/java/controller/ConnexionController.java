package controller;

import dao.UtilisateurDao;
import dao.UtilisateurDaoImpl;
import model.Utilisateur;
import view.ConsoleView;
import java.sql.SQLException;

public class ConnexionController {
    private ConsoleView vue = new ConsoleView();
    private UtilisateurDao utilisateurDao = new UtilisateurDAOImpl();

    public void lancer(){
        Utilisateur utilisateur =null;

        while(utilisateur == null){
            String email=
        }
    }

}