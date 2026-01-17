package org.ahmed.Gestion_des_surveillances.service;

import java.util.List;

import org.ahmed.Gestion_des_surveillances.entity.Enseignant;

public interface EnseignantService {
    Enseignant add(Enseignant e);
    List<Enseignant> getAll();
    Enseignant getById(Long id);
    Enseignant update(Long id, Enseignant e);
    void delete(Long id);
    int calculerChargeSurveillance(Enseignant enseignant);
    Enseignant addVoeu(Long idEnseignant, Long idSeance);
    Enseignant removeVoeu(Long idEnseignant, Long idSeance);

}

