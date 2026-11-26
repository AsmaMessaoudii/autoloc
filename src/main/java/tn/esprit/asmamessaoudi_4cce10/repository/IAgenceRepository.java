package tn.esprit.asmamessaoudi_4cce10.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.asmamessaoudi_4cce10.domain.Agence;

import java.util.List;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {
    List<Agence> findByVilleContainingIgnoreCaseAndAdresseContainingIgnoreCase(String ville, String adresse);

    List<Agence> findByNomContainingIgnoreCase(String nom);
}