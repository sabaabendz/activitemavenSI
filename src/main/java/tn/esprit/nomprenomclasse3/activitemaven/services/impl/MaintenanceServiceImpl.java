package tn.esprit.nomprenomclasse3.activitemaven.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Maintenance;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Vehicule;
import tn.esprit.nomprenomclasse3.activitemaven.exception.ResourceNotFoundException;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IMaintenanceRepository;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IVehiculeRepository;
import tn.esprit.nomprenomclasse3.activitemaven.services.IMaintenanceServices;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceServiceImpl implements IMaintenanceServices {

    private final IMaintenanceRepository repository;
    private final IVehiculeRepository vehiculeRepository;

    @Override
    @Transactional(readOnly = true)
    public Maintenance getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Maintenance", id));
    }

    @Override
    @Transactional
    public Maintenance add(Maintenance entity) {
        return repository.save(entity);
    }

    @Override
    @Transactional
    public Maintenance update(Maintenance entity) {
        if (entity.getIdMaintenance() == null) {
            throw new IllegalArgumentException("Un id est requis pour mettre à jour une Maintenance.");
        }
        if (!repository.existsById(entity.getIdMaintenance())) {
            throw new ResourceNotFoundException("Maintenance", entity.getIdMaintenance());
        }
        return repository.save(entity);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Maintenance", id);
        }
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Maintenance> findAll() {
        return repository.findAll();
    }

    @Override
    @Transactional
    public Maintenance planifierMaintenance(Long vehiculeId, Maintenance maintenance) {
        Vehicule vehicule = vehiculeRepository.findById(vehiculeId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", vehiculeId));
        vehicule.addMaintenance(maintenance);
        return repository.save(maintenance);
    }
}
