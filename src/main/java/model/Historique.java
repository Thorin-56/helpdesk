package model;

import java.time.LocalDateTime;

public class Historique {
    private int id;
    private Utilisateur auteur;
    private Ticket ticket;
    private StatutTicket ancien_statut;
    private StatutTicket nouveau_statut;
    private LocalDateTime date_action ;

    public Historique(int id, StatutTicket ancien_statut, StatutTicket nouveau_statut, LocalDateTime date_action, Utilisateur auteur, Ticket ticket) {
        this.id = id;
        this.ancien_statut = ancien_statut;
        this.nouveau_statut = nouveau_statut;
        this.date_action = date_action;
        this.auteur = auteur;
        this.ticket = ticket;
    }

    public Historique(StatutTicket ancien_statut, StatutTicket nouveau_statut, LocalDateTime date_action, Utilisateur auteur, Ticket ticket) {
        this.id = id;
        this.ancien_statut = ancien_statut;
        this.nouveau_statut = nouveau_statut;
        this.date_action = date_action;
        this.auteur = auteur;
        this.ticket = ticket;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public StatutTicket getAncien_statut() {
        return ancien_statut;
    }

    public void setAncien_statut(StatutTicket ancien_statut) {
        this.ancien_statut = ancien_statut;
    }

    public StatutTicket getNouveau_statut() {
        return nouveau_statut;
    }

    public void setNouveau_statut(StatutTicket nouveau_statut) {
        this.nouveau_statut = nouveau_statut;
    }

    public LocalDateTime getDate_action() {
        return date_action;
    }

    public void setDate_action(LocalDateTime date_action) {
        this.date_action = date_action;
    }

    public Utilisateur getAuteur() {
        return auteur;
    }

    public void setAuteur(Utilisateur auteur) {
        this.auteur = auteur;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    @Override
    public String toString() {
        return "Historique{" +
                "id_historique=" + id +
                ", ancien_statut='" + ancien_statut + '\'' +
                ", nouveau_statut='" + nouveau_statut + '\'' +
                ", date_action=" + date_action +
                ", auteur=" + auteur +
                ", ticket=" + ticket +
                '}';
    }
}
