package gestion_des_projet.soa.projetmembre.dto;

import gestion_des_projet.soa.projetmembre.entities.Projet.StatutProjet;
import java.time.LocalDate;
import java.util.List;

public class ProjetDTO {
    private Long id;
    private String titre;
    private String description;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutProjet statut;
    private List<MembreDTO> membres;

    public ProjetDTO() {
    }

    public ProjetDTO(Long id, String titre, String description, LocalDate dateDebut,
                     LocalDate dateFin, StatutProjet statut, List<MembreDTO> membres) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.statut = statut;
        this.membres = membres;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }

    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }

    public StatutProjet getStatut() { return statut; }
    public void setStatut(StatutProjet statut) { this.statut = statut; }

    public List<MembreDTO> getMembres() { return membres; }
    public void setMembres(List<MembreDTO> membres) { this.membres = membres; }
}