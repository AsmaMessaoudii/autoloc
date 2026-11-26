package tn.esprit.asmamessaoudi_4cce10.web.dto.dto;

import tn.esprit.asmamessaoudi_4cce10.domain.CategorieVehicule;
import tn.esprit.asmamessaoudi_4cce10.domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public record VehiculeResponseDTO(
        Long id,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut,
        String nomAgence,
        List<String> libellesEquipements) { }
