package gestion_des_projet.soa.projetmembre.services;

import gestion_des_projet.soa.projetmembre.dto.MembreDTO;
import gestion_des_projet.soa.projetmembre.entities.Membre;
import gestion_des_projet.soa.projetmembre.repositories.MembreRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class MembreService implements UserDetailsService {

    private final MembreRepository membreRepository;
    private final PasswordEncoder passwordEncoder;

    public MembreService(MembreRepository membreRepository, PasswordEncoder passwordEncoder) {
        this.membreRepository = membreRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Optional<Membre> membreOpt = membreRepository.findByEmail(email);
        if (!membreOpt.isPresent()) {
            throw new UsernameNotFoundException("Utilisateur non trouvé: " + email);
        }
        Membre membre = membreOpt.get();

        return new User(
                membre.getEmail(),
                membre.getMotDePasse(),
                Collections.singletonList(new SimpleGrantedAuthority(membre.getRole().toString()))
        );
    }

    public List<MembreDTO> getAllMembres() {
        List<Membre> membres = membreRepository.findAll();
        return membres.stream()
                .map(membre -> convertToDTO(membre))
                .collect(Collectors.toList());
    }

    public MembreDTO getMembreById(Long id) {
        Optional<Membre> membreOpt = membreRepository.findById(id);
        if (!membreOpt.isPresent()) {
            throw new RuntimeException("Membre non trouvé");
        }
        return convertToDTO(membreOpt.get());
    }

    public MembreDTO createMembre(Membre membre) {
        if (membreRepository.existsByEmail(membre.getEmail())) {
            throw new RuntimeException("Email déjà utilisé");
        }
        membre.setMotDePasse(passwordEncoder.encode(membre.getMotDePasse()));
        Membre savedMembre = membreRepository.save(membre);
        return convertToDTO(savedMembre);
    }

    public MembreDTO updateMembre(Long id, Membre membreDetails) {
        Optional<Membre> membreOpt = membreRepository.findById(id);
        if (!membreOpt.isPresent()) {
            throw new RuntimeException("Membre non trouvé");
        }

        Membre membre = membreOpt.get();
        membre.setNom(membreDetails.getNom());
        membre.setPrenom(membreDetails.getPrenom());
        membre.setEmail(membreDetails.getEmail());
        if (membreDetails.getMotDePasse() != null && !membreDetails.getMotDePasse().isEmpty()) {
            membre.setMotDePasse(passwordEncoder.encode(membreDetails.getMotDePasse()));
        }
        membre.setRole(membreDetails.getRole());

        Membre savedMembre = membreRepository.save(membre);
        return convertToDTO(savedMembre);
    }

    public void deleteMembre(Long id) {
        membreRepository.deleteById(id);
    }

    private MembreDTO convertToDTO(Membre membre) {
        return new MembreDTO(
                membre.getId(),
                membre.getNom(),
                membre.getPrenom(),
                membre.getEmail(),
                membre.getRole()
        );
    }
}