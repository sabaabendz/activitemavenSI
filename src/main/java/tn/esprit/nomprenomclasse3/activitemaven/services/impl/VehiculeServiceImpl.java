package tn.esprit.nomprenomclasse3.activitemaven.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.nomprenomclasse3.activitemaven.dto.NbVehiculesAgenceDTO;
import tn.esprit.nomprenomclasse3.activitemaven.dto.VehiculeRequestDTO;
import tn.esprit.nomprenomclasse3.activitemaven.dto.VehiculeResponseDTO;
import tn.esprit.nomprenomclasse3.activitemaven.dto.VehiculeResumeDTO;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Agence;
import tn.esprit.nomprenomclasse3.activitemaven.entities.CategorieVehicule;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Equipement;
import tn.esprit.nomprenomclasse3.activitemaven.entities.StatutVehicule;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Vehicule;
import tn.esprit.nomprenomclasse3.activitemaven.exception.BusinessRuleException;
import tn.esprit.nomprenomclasse3.activitemaven.exception.ResourceNotFoundException;
import tn.esprit.nomprenomclasse3.activitemaven.mapper.VehiculeMapper;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IAgenceRepository;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IEquipementRepository;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IVehiculeRepository;
import tn.esprit.nomprenomclasse3.activitemaven.services.IVehiculeServices;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeServices {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;
    private final VehiculeMapper vehiculeMapper;

    // ── CRUD DTO (Étape 4) ────────────────────────────────────────────────────

    @Override
    @Transactional(readOnly = true)
    public VehiculeResponseDTO findById(Long id) {
        Vehicule vehicule = vehiculeRepository.findByIdAvecEquipements(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findAll() {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findAll());
    }

    @Override
    @Transactional
    public VehiculeResponseDTO create(VehiculeRequestDTO dto) {
        if (vehiculeRepository.existsByImmatriculation(dto.immatriculation())) {
            throw new BusinessRuleException("Un véhicule avec l'immatriculation " + dto.immatriculation() + " existe déjà.");
        }
        Vehicule vehicule = vehiculeMapper.toEntity(dto);
        Agence agence = agenceRepository.findById(dto.agenceId())
                .orElseThrow(() -> new ResourceNotFoundException("Agence", dto.agenceId()));
        agence.addVehicule(vehicule);
        Vehicule saved = vehiculeRepository.save(vehicule);
        return vehiculeMapper.toDto(saved);
    }

    @Override
    @Transactional
    public VehiculeResponseDTO update(Long id, VehiculeRequestDTO dto) {
        Vehicule vehicule = vehiculeRepository.findByIdAvecEquipements(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));

        if (!vehicule.getImmatriculation().equals(dto.immatriculation())
                && vehiculeRepository.existsByImmatriculation(dto.immatriculation())) {
            throw new BusinessRuleException("Un véhicule avec l'immatriculation " + dto.immatriculation() + " existe déjà.");
        }

        vehicule.setImmatriculation(dto.immatriculation());
        vehicule.setMarque(dto.marque());
        vehicule.setModele(dto.modele());
        vehicule.setCategorie(dto.categorie());
        vehicule.setTarifJournalier(dto.tarifJournalier());

        if (vehicule.getAgence() == null || !vehicule.getAgence().getIdAgence().equals(dto.agenceId())) {
            if (vehicule.getAgence() != null) {
                vehicule.getAgence().removeVehicule(vehicule);
            }
            Agence nouvelleAgence = agenceRepository.findById(dto.agenceId())
                    .orElseThrow(() -> new ResourceNotFoundException("Agence", dto.agenceId()));
            nouvelleAgence.addVehicule(vehicule);
        }

        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Vehicule vehicule = vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
        if (vehicule.getAgence() != null) {
            vehicule.getAgence().removeVehicule(vehicule);
        }
        vehiculeRepository.delete(vehicule);
    }

    // ── Affectations (Atelier 8) ──────────────────────────────────────────────

    @Override
    @Transactional
    public VehiculeResponseDTO affecterEquipement(Long vehiculeId, Long equipementId) {
        Vehicule vehicule = vehiculeRepository.findByIdAvecEquipements(vehiculeId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", vehiculeId));
        Equipement equipement = equipementRepository.findById(equipementId)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", equipementId));

        if (vehicule.getEquipements().contains(equipement)) {
            throw new BusinessRuleException("L'équipement " + equipementId + " est déjà affecté au véhicule " + vehiculeId + ".");
        }

        vehicule.addEquipement(equipement);
        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    @Transactional
    public VehiculeResponseDTO desaffecterEquipement(Long vehiculeId, Long equipementId) {
        Vehicule vehicule = vehiculeRepository.findByIdAvecEquipements(vehiculeId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", vehiculeId));
        Equipement equipement = equipementRepository.findById(equipementId)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", equipementId));

        if (!vehicule.getEquipements().contains(equipement)) {
            throw new BusinessRuleException("L'équipement " + equipementId + " n'est pas affecté au véhicule " + vehiculeId + ".");
        }

        vehicule.removeEquipement(equipement);
        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    @Transactional
    public VehiculeResponseDTO transfererVehicule(Long vehiculeId, Long agenceCibleId) {
        Vehicule vehicule = vehiculeRepository.findByIdAvecEquipements(vehiculeId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", vehiculeId));
        if (vehicule.getAgence() != null) {
            vehicule.getAgence().removeVehicule(vehicule);
        }
        Agence cible = agenceRepository.findById(agenceCibleId)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", agenceCibleId));
        cible.addVehicule(vehicule);
        return vehiculeMapper.toDto(vehicule);
    }

    // ── Recherches Keywords (K1 à K10) ───────────────────────────────────────

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByMarque(String marque) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByMarque(marque));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByCategorieAndStatut(categorie, statut));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByTarifBetween(BigDecimal min, BigDecimal max) {
        return vehiculeMapper.toResumeDtoList(
                vehiculeRepository.findByTarifJournalierBetweenOrderByTarifJournalierAsc(min, max));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByModeleContaining(String motCle) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByModeleContainingIgnoreCase(motCle));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByCategorieIn(List<CategorieVehicule> categories) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByCategorieIn(categories));
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByImmatriculation(String immatriculation) {
        return vehiculeRepository.existsByImmatriculation(immatriculation);
    }

    @Override
    @Transactional(readOnly = true)
    public long countByStatut(StatutVehicule statut) {
        return vehiculeRepository.countByStatut(statut);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findTop3MoinsChers() {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findTop3ByOrderByTarifJournalierAsc());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByAgenceId(Long agenceId) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByAgenceIdAgence(agenceId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findSansAgence() {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByAgenceIsNull());
    }

    // ── Recherches jointures JPQL (J1 à J8) ──────────────────────────────────

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByVilleAgence(String ville) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByVilleAgence(ville));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByEquipement(String libelle) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByEquipement(libelle));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findAvecAuMoinsNEquipements(n));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findReservesParClient(Long clientId) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findReservesParClient(clientId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findJamaisReserves() {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findJamaisReserves());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findEnMaintenanceLe(date));
    }

    @Override
    @Transactional(readOnly = true)
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return vehiculeRepository.compterParAgence();
    }
}
