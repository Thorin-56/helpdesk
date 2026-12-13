package model;

import java.time.LocalDateTime;

public class Ticket {
    private int id;
    private String titre;
    private String description;
    private Priorite priorite;
    private StatutTicket status;
    private LocalDateTime dateCreation;
    private LocalDateTime dateResolutuon;
    private String solution;

    private Utilisateur technicien;
    private Utilisateur demandeur;
    private Categorie categorie;

    public Ticket(int id, String titre, String description, Priorite priorite, StatutTicket status, LocalDateTime dateCreation, LocalDateTime dateResolution, String solution, Utilisateur technicien, Utilisateur demandeur, Categorie categorie) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.priorite = priorite;
        this.status = status;
        this.dateCreation = dateCreation;
        this.dateResolutuon = dateResolution;
        this.solution = solution;
        this.technicien = technicien;
        this.demandeur = demandeur;
        this.categorie = categorie;
    }

    public Ticket(String titre, String description, Priorite priorite, StatutTicket status, LocalDateTime dateCreation, Utilisateur demandeur, Categorie categorie) {
        this.titre = titre;
        this.description = description;
        this.priorite = priorite;
        this.status = status;
        this.dateCreation = dateCreation;
        this.demandeur = demandeur;
        this.categorie = categorie;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Priorite getPriorite() {
        return priorite;
    }

    public void setPriorite(Priorite priorite) {
        this.priorite = priorite;
    }

    public StatutTicket getStatut() {
        return status;
    }

    public void setStatus(StatutTicket status) {
        this.status = status;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime date_creation) {
        this.dateCreation = date_creation;
    }

    public LocalDateTime getDateResolution() {
        return dateResolutuon;
    }

    public void setDateResolution(LocalDateTime date_resolutuon) {
        this.dateResolutuon = date_resolutuon;
    }

    public String getSolution() {
        return solution;
    }

    public void setSolution(String solution) {
        this.solution = solution;
    }

    public Utilisateur getTechnicien() {
        return technicien;
    }

    public void setTechnicien(Utilisateur technicien) {
        this.technicien = technicien;
    }

    public Utilisateur getDemandeur() {
        return demandeur;
    }

    public void setDemandeur(Utilisateur demandeur) {
        this.demandeur = demandeur;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", titre='" + titre + '\'' +
                ", description='" + description + '\'' +
                ", priorite='" + priorite + '\'' +
                ", status=" + status +
                ", date_creation=" + dateCreation +
                ", date_resolutuon=" + dateResolutuon +
                ", solution='" + solution + '\'' +
                ", technicien=" + technicien +
                ", demandeur=" + demandeur +
                ", categorie=" + categorie +
                '}';
    }
}
