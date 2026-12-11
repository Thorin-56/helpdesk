package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Ticket {
    private int id;
    private String titre;
    private String description;
    private Priorite priorite;
    private StatutTicket status;
    private LocalDateTime date_creation;
    private LocalDateTime date_resolutuon;
    private String solution;

    private Utilisateur technicien;
    private Utilisateur demandeur;
    private Categorie categorie;

    public Ticket(int id, String titre, String description, Priorite priorite, StatutTicket status, LocalDateTime date_creation, LocalDateTime date_resolution, String solution, Utilisateur technicien, Utilisateur demandeur, Categorie categorie) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.priorite = priorite;
        this.status = status;
        this.date_creation = date_creation;
        this.date_resolutuon = date_resolution;
        this.solution = solution;
        this.technicien = technicien;
        this.demandeur = demandeur;
        this.categorie = categorie;
    }

    public Ticket(String titre, String description, Priorite priorite, StatutTicket status, LocalDateTime date_creation, Utilisateur demandeur, Categorie categorie) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.priorite = priorite;
        this.status = status;
        this.date_creation = date_creation;
        this.solution = solution;
        this.technicien = technicien;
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

    public StatutTicket getStatus() {
        return status;
    }

    public void setStatus(StatutTicket status) {
        this.status = status;
    }

    public LocalDateTime getDate_creation() {
        return date_creation;
    }

    public void setDate_creation(LocalDateTime date_creation) {
        this.date_creation = date_creation;
    }

    public LocalDateTime getDate_resolutuon() {
        return date_resolutuon;
    }

    public void setDate_resolutuon(LocalDateTime date_resolutuon) {
        this.date_resolutuon = date_resolutuon;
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
                ", date_creation=" + date_creation +
                ", date_resolutuon=" + date_resolutuon +
                ", solution='" + solution + '\'' +
                ", technicien=" + technicien +
                ", demandeur=" + demandeur +
                ", categorie=" + categorie +
                '}';
    }
}
