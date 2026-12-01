package tn.esprit.nomprenomclasse3.activitemaven.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Equipement;
import tn.esprit.nomprenomclasse3.activitemaven.exception.ResourceNotFoundException;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IEquipementRepository;
import tn.esprit.nomprenomclasse3.activitemaven.services.IEquipementServices;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipementServiceImpl implements IEquipementServices {

    private final IEquipementRepository repository;

    @Override
    @Transactional(readOnly = true)
    public Equipement getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", id));
    }

    @Override
    @Transactional
    public Equipement add(Equipement entity) {
        return repository.save(entity);
    }

    @Override
    @Transactional
    public Equipement update(Equipement entity) {
        if (entity.getIdEquipement() == null) {
            throw new IllegalArgumentException("Un id est requis pour mettre à jour un Equipement.");
        }
        if (!repository.existsById(entity.getIdEquipement())) {
            throw new ResourceNotFoundException("Equipement", entity.getIdEquipement());
        }
        return repository.save(entity);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Equipement", id);
        }
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Equipement> findAll() {
        return repository.findAll();
    }
}
