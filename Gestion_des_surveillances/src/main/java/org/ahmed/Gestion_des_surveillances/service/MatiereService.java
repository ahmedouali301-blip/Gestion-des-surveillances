package org.ahmed.Gestion_des_surveillances.service;

import java.util.List;
import org.ahmed.Gestion_des_surveillances.entity.Matiere;

public interface MatiereService {
    Matiere add(Matiere m);
    List<Matiere> getAll();
    Matiere getById(Long id);
    Matiere update(Long id, Matiere m);
    void delete(Long id);
    int countVoeuxForMatiere(Matiere matiere);
    int calculerNombreEnsMat(Matiere matiere);

}

