package org.ahmed.Gestion_des_surveillances.service.impl;

import java.util.List;
import java.util.Set;
import org.ahmed.Gestion_des_surveillances.entity.Matiere;
import org.ahmed.Gestion_des_surveillances.repository.EnseignantRepository;
import org.ahmed.Gestion_des_surveillances.repository.MatiereRepository;
import org.ahmed.Gestion_des_surveillances.service.MatiereService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MatiereServiceImpl implements MatiereService {

    @Autowired
    private MatiereRepository matiereRepository;
    @Autowired
    private EnseignantRepository enseignantRepository;

    @Override
    public Matiere add(Matiere m) {
        return matiereRepository.save(m);
    }

    @Override
    public List<Matiere> getAll() {
        return matiereRepository.findAll();
    }

    @Override
    public Matiere getById(Long id) {
        return matiereRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matiere not found"));
    }

    @Override
    public Matiere update(Long id, Matiere m) {
        Matiere exist = getById(id);

        exist.setNom(m.getNom());
        exist.setNbPaquets(m.getNbPaquets());
        exist.setSeance(m.getSeance()); 

        return matiereRepository.save(exist);
    }


    @Override
    public void delete(Long id) {
        matiereRepository.deleteById(id);
    }
    @Override
    public int countVoeuxForMatiere(Matiere matiere) {
        if (matiere.getSeance() == null) return 0;

        Long seanceId = matiere.getSeance().getId();
        
        return (int) enseignantRepository.findAll().stream()
            .filter(e -> e.getVoeux().stream().anyMatch(s -> s.getId().equals(seanceId)))
            .count();
    }
    public int calculerNombreEnsMat(Matiere matiere) {
        if (matiere == null || matiere.getSeance() == null) {
            return 0;
        }

        Set<Matiere> matieres = matiere.getSeance().getMatieresPlanifiees();
        if (matieres == null || matieres.isEmpty()) {
            return 0;
        }

        int totalPaquets = matieres.stream()
                .mapToInt(m -> Math.max(m.getNbPaquets(), 0))
                .sum();

        return (int) Math.ceil(totalPaquets * 1.5);
    }


}

