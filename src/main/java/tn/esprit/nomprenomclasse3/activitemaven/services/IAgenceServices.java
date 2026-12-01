package tn.esprit.nomprenomclasse3.activitemaven.services;

import tn.esprit.nomprenomclasse3.activitemaven.entities.Agence;

import java.util.List;

public interface IAgenceServices {
    Agence getById(Long id);
    Agence add(Agence entity);
    Agence update(Agence entity);
    void deleteById(Long id);
    List<Agence> findAll();

    Agence affecterEmploye(Long agenceId, Long employeId);
    Agence desaffecterEmploye(Long agenceId, Long employeId);

    Agence affecterVehicule(Long agenceId, Long vehiculeId);
    Agence desaffecterVehicule(Long agenceId, Long vehiculeId);
}
