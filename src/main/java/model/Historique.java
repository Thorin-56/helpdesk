package model;

import java.time.LocalDateTime;

public class Historique {
    private int id;
    private Utilisateur auteur;
    private Ticket ticket;
    private StatutTicket ancienStatut;
    private StatutTicket nouveauStatut;
    private LocalDateTime dateAction;

    public Historique(int id, StatutTicket ancienStatut, StatutTicket nouveauStatut, LocalDateTime dateAction, Utilisateur auteur, Ticket ticket) {
        this.id = id;
        this.ancienStatut = ancienStatut;
        this.nouveauStatut = nouveauStatut;
        this.dateAction = dateAction;
        this.auteur = auteur;
        this.ticket = ticket;
    }

    public Historique(StatutTicket ancienStatut, StatutTicket nouveauStatut, LocalDateTime dateAction, Utilisateur auteur, Ticket ticket) {
        this.ancienStatut = ancienStatut;
        this.nouveauStatut = nouveauStatut;
        this.dateAction = dateAction;
        this.auteur = auteur;
        this.ticket = ticket;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public StatutTicket getAncienStatut() {
        return ancienStatut;
    }

    public void setAncienStatut(StatutTicket ancienStatut) {
        this.ancienStatut = ancienStatut;
    }

    public StatutTicket getNouveauStatut() {
        return nouveauStatut;
    }

    public void setNouveauStatut(StatutTicket nouveauStatut) {
        this.nouveauStatut = nouveauStatut;
    }

    public LocalDateTime getDateAction() {
        return dateAction;
    }

    public void setDateAction(LocalDateTime dateAction) {
        this.dateAction = dateAction;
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
                ", ancienStatut='" + ancienStatut + '\'' +
                ", nouveauStatut='" + nouveauStatut + '\'' +
                ", dateAction=" + dateAction +
                ", auteur=" + auteur +
                ", ticket=" + ticket +
                '}';
    }
}
