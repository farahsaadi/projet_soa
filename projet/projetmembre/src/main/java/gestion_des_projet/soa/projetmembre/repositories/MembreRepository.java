package gestion_des_projet.soa.projetmembre.repositories;

import gestion_des_projet.soa.projetmembre.entities.Membre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MembreRepository extends JpaRepository<Membre, Long> {
    Optional<Membre> findByEmail(String email);
    boolean existsByEmail(String email);
}