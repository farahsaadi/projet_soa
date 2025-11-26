package gestion_des_projet.soa.projetmembre.repositories;

import gestion_des_projet.soa.projetmembre.entities.Projet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjetRepository extends JpaRepository<Projet, Long> {
    List<Projet> findByStatut(Projet.StatutProjet statut);
}