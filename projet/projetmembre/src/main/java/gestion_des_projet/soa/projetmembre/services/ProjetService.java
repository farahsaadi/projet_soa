package gestion_des_projet.soa.projetmembre.services;

import gestion_des_projet.soa.projetmembre.dto.MembreDTO;
import gestion_des_projet.soa.projetmembre.dto.ProjetDTO;
import gestion_des_projet.soa.projetmembre.entities.Membre;
import gestion_des_projet.soa.projetmembre.entities.Projet;
import gestion_des_projet.soa.projetmembre.repositories.MembreRepository;
import gestion_des_projet.soa.projetmembre.repositories.ProjetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProjetService {

    private final ProjetRepository projetRepository;
    private final MembreRepository membreRepository;

    public ProjetService(ProjetRepository projetRepository, MembreRepository membreRepository) {
        this.projetRepository = projetRepository;
        this.membreRepository = membreRepository;
    }

    public List<ProjetDTO> getAllProjets() {
        List<Projet> projets = projetRepository.findAll();
        return projets.stream()
                .map(projet -> convertToDTO(projet))
                .collect(Collectors.toList());
    }

    public ProjetDTO getProjetById(Long id) {
        Optional<Projet> projetOpt = projetRepository.findById(id);
        if (!projetOpt.isPresent()) {
            throw new RuntimeException("Projet non trouvé");
        }
        return convertToDTO(projetOpt.get());
    }

    public ProjetDTO createProjet(Projet projet) {
        Projet savedProjet = projetRepository.save(projet);
        return convertToDTO(savedProjet);
    }

    public ProjetDTO updateProjet(Long id, Projet projetDetails) {
        Optional<Projet> projetOpt = projetRepository.findById(id);
        if (!projetOpt.isPresent()) {
            throw new RuntimeException("Projet non trouvé");
        }

        Projet projet = projetOpt.get();
        projet.setTitre(projetDetails.getTitre());
        projet.setDescription(projetDetails.getDescription());
        projet.setDateDebut(projetDetails.getDateDebut());
        projet.setDateFin(projetDetails.getDateFin());
        projet.setStatut(projetDetails.getStatut());

        Projet savedProjet = projetRepository.save(projet);
        return convertToDTO(savedProjet);
    }

    public void deleteProjet(Long id) {
        projetRepository.deleteById(id);
    }

    public ProjetDTO assignMembreToProjet(Long projetId, Long membreId) {
        Optional<Projet> projetOpt = projetRepository.findById(projetId);
        Optional<Membre> membreOpt = membreRepository.findById(membreId);

        if (!projetOpt.isPresent()) {
            throw new RuntimeException("Projet non trouvé");
        }
        if (!membreOpt.isPresent()) {
            throw new RuntimeException("Membre non trouvé");
        }

        Projet projet = projetOpt.get();
        Membre membre = membreOpt.get();

        projet.getMembres().add(membre);
        Projet savedProjet = projetRepository.save(projet);
        return convertToDTO(savedProjet);
    }

    public ProjetDTO removeMembreFromProjet(Long projetId, Long membreId) {
        Optional<Projet> projetOpt = projetRepository.findById(projetId);
        if (!projetOpt.isPresent()) {
            throw new RuntimeException("Projet non trouvé");
        }

        Projet projet = projetOpt.get();
        projet.getMembres().removeIf(m -> m.getId().equals(membreId));
        Projet savedProjet = projetRepository.save(projet);
        return convertToDTO(savedProjet);
    }

    private ProjetDTO convertToDTO(Projet projet) {
        List<MembreDTO> membreDTOs = projet.getMembres().stream()
                .map(m -> new MembreDTO(m.getId(), m.getNom(), m.getPrenom(), m.getEmail(), m.getRole()))
                .collect(Collectors.toList());

        return new ProjetDTO(
                projet.getId(),
                projet.getTitre(),
                projet.getDescription(),
                projet.getDateDebut(),
                projet.getDateFin(),
                projet.getStatut(),
                membreDTOs
        );
    }
}