package tn.esprit.nomprenomclasse3.activitemaven.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Client;
import tn.esprit.nomprenomclasse3.activitemaven.exception.ResourceNotFoundException;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IClientRepository;
import tn.esprit.nomprenomclasse3.activitemaven.services.IClientServices;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClientServices {

    private final IClientRepository repository;

    @Override
    @Transactional(readOnly = true)
    public Client getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client", id));
    }

    @Override
    @Transactional
    public Client add(Client entity) {
        return repository.save(entity);
    }

    @Override
    @Transactional
    public Client update(Client entity) {
        if (entity.getIdClient() == null) {
            throw new IllegalArgumentException("Un id est requis pour mettre à jour un Client.");
        }
        if (!repository.existsById(entity.getIdClient())) {
            throw new ResourceNotFoundException("Client", entity.getIdClient());
        }
        return repository.save(entity);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Client", id);
        }
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Client> findAll() {
        return repository.findAll();
    }
}
