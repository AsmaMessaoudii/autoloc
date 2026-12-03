package tn.esprit.asmamessaoudi_4cce10.Service;

import tn.esprit.asmamessaoudi_4cce10.domain.CategorieVehicule;
import tn.esprit.asmamessaoudi_4cce10.domain.StatutVehicule;
import tn.esprit.asmamessaoudi_4cce10.domain.Vehicule;
import tn.esprit.asmamessaoudi_4cce10.web.dto.dto.VehiculeDTO;
import tn.esprit.asmamessaoudi_4cce10.web.dto.dto.VehiculeRequestDTO;
import tn.esprit.asmamessaoudi_4cce10.web.dto.dto.VehiculeResponseDTO;
import tn.esprit.asmamessaoudi_4cce10.web.dto.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeServices {
    VehiculeResponseDTO create(VehiculeRequestDTO dto);

    VehiculeResponseDTO findById(Long id);

    List<VehiculeResumeDTO> findAll();

    VehiculeDTO toDTO(Vehicule vehicule);

    Vehicule update(Long id, Vehicule vehicule);

    void deleteById(Long id);

    Vehicule update(Vehicule vehicule);

    Vehicule assignAgence(Long idVehicule, Long idAgence);

    Vehicule assignEquipement(Long idVehicule, Long idEquipement);
    void unassignEquipement(Long idVehicule, Long idEquipement);
    Vehicule addAndAssignAgence(Vehicule vehicule, Long idAgence);

    // Keywords K1 à K10
    List<VehiculeResumeDTO> findByMarque(String marque);
    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);
    List<VehiculeResumeDTO> findByTarifBetween(BigDecimal min, BigDecimal max);
    List<VehiculeResumeDTO> findByModeleContaining(String motCle);
    List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories);
    boolean existsByImmatriculation(String immatriculation);
    long countByStatut(StatutVehicule statut);
    List<VehiculeResumeDTO> findTop3MoinsChers();
    List<VehiculeResumeDTO> findByAgence(Long agenceId);
    List<VehiculeResumeDTO> findSansAgence();

    void vehiculesDispo();
}
