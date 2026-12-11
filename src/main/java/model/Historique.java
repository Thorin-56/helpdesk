package model;

import java.time.LocalDate;

public class Historique {
    private int id_historique;
    private int id_ticket;
    private String ancien_statut;
    private String nouveau_statut;
    private LocalDate date_action ;
    private Utilisateur auteur;
    private Utilisateur ticket;

    public Historique(int id_historique, int id_ticket, String ancien_statut, String nouveau_statut, LocalDate date_action, Utilisateur auteur, Utilisateur ticket) {
        this.id_historique = id_historique;
        this.id_ticket = id_ticket;
        this.ancien_statut = ancien_statut;
        this.nouveau_statut = nouveau_statut;
        this.date_action = date_action;
        this.auteur = auteur;
        this.ticket = ticket;
    }

    public int getId_historique() {
        return id_historique;
    }

    public void setId_historique(int id_historique) {
        this.id_historique = id_historique;
    }

    public int getId_ticket() {
        return id_ticket;
    }

    public void setId_ticket(int id_ticket) {
        this.id_ticket = id_ticket;
    }

    public String getAncien_statut() {
        return ancien_statut;
    }

    public void setAncien_statut(String ancien_statut) {
        this.ancien_statut = ancien_statut;
    }

    public String getNouveau_statut() {
        return nouveau_statut;
    }

    public void setNouveau_statut(String nouveau_statut) {
        this.nouveau_statut = nouveau_statut;
    }

    public LocalDate getDate_action() {
        return date_action;
    }

    public void setDate_action(LocalDate date_action) {
        this.date_action = date_action;
    }

    public Utilisateur getAuteur() {
        return auteur;
    }

    public void setAuteur(Utilisateur auteur) {
        this.auteur = auteur;
    }

    public Utilisateur getTicket() {
        return ticket;
    }

    public void setTicket(Utilisateur ticket) {
        this.ticket = ticket;
    }

    @Override
    public String toString() {
        return "Historique{" +
                "id_historique=" + id_historique +
                ", id_ticket=" + id_ticket +
                ", ancien_statut='" + ancien_statut + '\'' +
                ", nouveau_statut='" + nouveau_statut + '\'' +
                ", date_action=" + date_action +
                ", auteur=" + auteur +
                ", ticket=" + ticket +
                '}';
    }
}
