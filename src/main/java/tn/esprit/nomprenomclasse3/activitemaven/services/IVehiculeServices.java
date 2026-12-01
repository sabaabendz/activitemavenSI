package tn.esprit.nomprenomclasse3.activitemaven.services;

import tn.esprit.nomprenomclasse3.activitemaven.dto.NbVehiculesAgenceDTO;
import tn.esprit.nomprenomclasse3.activitemaven.dto.VehiculeRequestDTO;
import tn.esprit.nomprenomclasse3.activitemaven.dto.VehiculeResponseDTO;
import tn.esprit.nomprenomclasse3.activitemaven.dto.VehiculeResumeDTO;
import tn.esprit.nomprenomclasse3.activitemaven.entities.CategorieVehicule;
import tn.esprit.nomprenomclasse3.activitemaven.entities.StatutVehicule;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IVehiculeServices {

    // CRUD DTO (TP Vehicule Étape 4)
    VehiculeResponseDTO findById(Long id);
    List<VehiculeResumeDTO> findAll();
    VehiculeResponseDTO create(VehiculeRequestDTO dto);
    VehiculeResponseDTO update(Long id, VehiculeRequestDTO dto);
    void deleteById(Long id);

    // Affectation / désaffectation équipements & transfert (Atelier 8)
    VehiculeResponseDTO affecterEquipement(Long vehiculeId, Long equipementId);
    VehiculeResponseDTO desaffecterEquipement(Long vehiculeId, Long equipementId);
    VehiculeResponseDTO transfererVehicule(Long vehiculeId, Long agenceCibleId);

    // Recherches Keywords (K1 à K10)
    List<VehiculeResumeDTO> findByMarque(String marque);
    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);
    List<VehiculeResumeDTO> findByTarifBetween(BigDecimal min, BigDecimal max);
    List<VehiculeResumeDTO> findByModeleContaining(String motCle);
    List<VehiculeResumeDTO> findByCategorieIn(List<CategorieVehicule> categories);
    boolean existsByImmatriculation(String immatriculation);
    long countByStatut(StatutVehicule statut);
    List<VehiculeResumeDTO> findTop3MoinsChers();
    List<VehiculeResumeDTO> findByAgenceId(Long agenceId);
    List<VehiculeResumeDTO> findSansAgence();

    // Recherches jointures JPQL (J1 à J8)
    List<VehiculeResumeDTO> findByVilleAgence(String ville);
    List<VehiculeResumeDTO> findByEquipement(String libelle);
    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);
    List<VehiculeResumeDTO> findReservesParClient(Long clientId);
    List<VehiculeResumeDTO> findJamaisReserves();
    List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date);
    List<NbVehiculesAgenceDTO> compterParAgence();
}
