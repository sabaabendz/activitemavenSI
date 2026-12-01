package tn.esprit.nomprenomclasse3.activitemaven.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Employe;
import tn.esprit.nomprenomclasse3.activitemaven.exception.ResourceNotFoundException;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IEmployeRepository;
import tn.esprit.nomprenomclasse3.activitemaven.services.IEmployeServices;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeServiceImpl implements IEmployeServices {

    private final IEmployeRepository repository;

    @Override
    @Transactional(readOnly = true)
    public Employe getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employe", id));
    }

    @Override
    @Transactional
    public Employe add(Employe entity) {
        return repository.save(entity);
    }

    @Override
    @Transactional
    public Employe update(Employe entity) {
        if (entity.getIdEmploye() == null) {
            throw new IllegalArgumentException("Un id est requis pour mettre à jour un Employe.");
        }
        if (!repository.existsById(entity.getIdEmploye())) {
            throw new ResourceNotFoundException("Employe", entity.getIdEmploye());
        }
        return repository.save(entity);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Employe", id);
        }
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Employe> findAll() {
        return repository.findAll();
    }
}
