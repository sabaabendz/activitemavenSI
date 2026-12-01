package tn.esprit.nomprenomclasse3.activitemaven.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Agence;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Employe;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Vehicule;
import tn.esprit.nomprenomclasse3.activitemaven.exception.BusinessRuleException;
import tn.esprit.nomprenomclasse3.activitemaven.exception.ResourceNotFoundException;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IAgenceRepository;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IEmployeRepository;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IVehiculeRepository;
import tn.esprit.nomprenomclasse3.activitemaven.services.IAgenceServices;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements IAgenceServices {

    private final IAgenceRepository agenceRepository;
    private final IEmployeRepository employeRepository;
    private final IVehiculeRepository vehiculeRepository;

    @Override
    @Transactional(readOnly = true)
    public Agence getById(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", id));
    }

    @Override
    @Transactional
    public Agence add(Agence entity) {
        return agenceRepository.save(entity);
    }

    @Override
    @Transactional
    public Agence update(Agence entity) {
        if (entity.getIdAgence() == null) {
            throw new IllegalArgumentException("Un id est requis pour mettre à jour une Agence.");
        }
        if (!agenceRepository.existsById(entity.getIdAgence())) {
            throw new ResourceNotFoundException("Agence", entity.getIdAgence());
        }
        return agenceRepository.save(entity);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!agenceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Agence", id);
        }
        agenceRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Agence> findAll() {
        return agenceRepository.findAll();
    }

    @Override
    @Transactional
    public Agence affecterEmploye(Long agenceId, Long employeId) {
        Agence agence = agenceRepository.findById(agenceId)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", agenceId));
        Employe employe = employeRepository.findById(employeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employe", employeId));

        if (employe.getAgence() != null) {
            if (employe.getAgence().getIdAgence().equals(agenceId)) {
                throw new BusinessRuleException("L'employé " + employeId + " est déjà affecté à l'agence " + agenceId + ".");
            }
            employe.getAgence().removeEmploye(employe);
        }

        agence.addEmploye(employe);
        return agence;
    }

    @Override
    @Transactional
    public Agence desaffecterEmploye(Long agenceId, Long employeId) {
        Agence agence = agenceRepository.findById(agenceId)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", agenceId));
        Employe employe = employeRepository.findById(employeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employe", employeId));

        if (employe.getAgence() == null || !employe.getAgence().getIdAgence().equals(agenceId)) {
            throw new BusinessRuleException("L'employé " + employeId + " n'est pas affecté à l'agence " + agenceId + ".");
        }

        agence.removeEmploye(employe);
        return agence;
    }

    @Override
    @Transactional
    public Agence affecterVehicule(Long agenceId, Long vehiculeId) {
        Agence agence = agenceRepository.findById(agenceId)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", agenceId));
        Vehicule vehicule = vehiculeRepository.findById(vehiculeId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", vehiculeId));

        if (vehicule.getAgence() != null && vehicule.getAgence().getIdAgence().equals(agenceId)) {
            throw new BusinessRuleException("Le véhicule " + vehiculeId + " est déjà affecté à l'agence " + agenceId + ".");
        }
        if (vehicule.getAgence() != null) {
            vehicule.getAgence().removeVehicule(vehicule);
        }

        agence.addVehicule(vehicule);
        return agence;
    }

    @Override
    @Transactional
    public Agence desaffecterVehicule(Long agenceId, Long vehiculeId) {
        Agence agence = agenceRepository.findById(agenceId)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", agenceId));
        Vehicule vehicule = vehiculeRepository.findById(vehiculeId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", vehiculeId));

        if (vehicule.getAgence() == null || !vehicule.getAgence().getIdAgence().equals(agenceId)) {
            throw new BusinessRuleException("Le véhicule " + vehiculeId + " n'est pas affecté à l'agence " + agenceId + ".");
        }

        agence.removeVehicule(vehicule);
        return agence;
    }
}
