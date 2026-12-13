package model;

import java.time.LocalDateTime;

public class Commentaire {
    private int id;
    private Ticket ticket;
    private Utilisateur auteur;
    private String text;
    private LocalDateTime dateCommentaire;

    public Commentaire(int id, Ticket ticket, Utilisateur auteur, String text, LocalDateTime dateCommentaire) {
        this.id = id;
        this.ticket = ticket;
        this.auteur = auteur;
        this.text = text;
        this.dateCommentaire = dateCommentaire;
    }

    public Commentaire(Ticket ticket, Utilisateur auteur, String text, LocalDateTime dateCommentaire) {
        this.ticket = ticket;
        this.auteur = auteur;
        this.text = text;
        this.dateCommentaire = dateCommentaire;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public Utilisateur getAuteur() {
        return auteur;
    }

    public void setAuteur(Utilisateur auteur) {
        this.auteur = auteur;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public LocalDateTime getDateCommentaire() {
        return dateCommentaire;
    }

    public void setDateCommentaire(LocalDateTime dateCommentaire) {
        this.dateCommentaire = dateCommentaire;
    }

    @Override
    public String toString() {
        return "Commentaire{" +
                "id=" + id +
                ", ticket=" + ticket +
                ", auteur=" + auteur +
                ", text='" + text + '\'' +
                ", dateCommentaire=" + dateCommentaire +
                '}';
    }
}
