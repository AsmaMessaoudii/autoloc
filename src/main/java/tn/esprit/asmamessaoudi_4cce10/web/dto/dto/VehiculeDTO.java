package tn.esprit.asmamessaoudi_4cce10.web.dto.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.asmamessaoudi_4cce10.domain.CategorieVehicule;
import tn.esprit.asmamessaoudi_4cce10.domain.Vehicule;

import java.math.BigDecimal;
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Setter

public class VehiculeDTO {
    private String immatriculation;
    private String marque;
    private String modele;
    private CategorieVehicule categorie;
    private BigDecimal tarifJournalier;
    private String nomAgence;


}
