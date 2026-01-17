package org.ahmed.Gestion_des_surveillances.service.impl;

import java.util.List;
import org.ahmed.Gestion_des_surveillances.entity.Enseignant;
import org.ahmed.Gestion_des_surveillances.entity.Seance;
import org.ahmed.Gestion_des_surveillances.repository.EnseignantRepository;
import org.ahmed.Gestion_des_surveillances.repository.SeanceRepository;
import org.ahmed.Gestion_des_surveillances.service.EnseignantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EnseignantServiceImpl implements EnseignantService {

    @Autowired
	public EnseignantRepository enseignantRepository;
    @Autowired
	public SeanceRepository seanceRepository; 


    @Override
    public Enseignant add(Enseignant e) {
        return enseignantRepository.save(e);
    }

    @Override
    public List<Enseignant> getAll() {
        return enseignantRepository.findAll();
    }

    @Override
    public Enseignant getById(Long id) {
        return enseignantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enseignant not found"));
    }

    @Override
    public Enseignant update(Long id, Enseignant e) {
        Enseignant exist = getById(id);
        exist.setNom(e.getNom());
        exist.setPrenom(e.getPrenom());
        exist.setEmail(e.getEmail());
        exist.setPassword(e.getPassword());
        exist.setTel(e.getTel());
        exist.setGrade(e.getGrade());
        exist.setMatieres(e.getMatieres());
        exist.setVoeux(e.getVoeux());
        return enseignantRepository.save(exist);
    }

    @Override
    public void delete(Long id) {
        enseignantRepository.deleteById(id);
    }

    public int calculerChargeSurveillance(Enseignant enseignant) {
        int nbMatieres = enseignant.getMatieres() != null ? enseignant.getMatieres().size() : 0;
        double charge = (enseignant.getGrade().getChargeEnseignement() * 1.5) - nbMatieres;
        return (int) Math.ceil(charge);
    }
    @Override
    public Enseignant addVoeu(Long idEnseignant, Long idSeance) {
        Enseignant e = getById(idEnseignant);
        Seance s = seanceRepository.findById(idSeance)
                .orElseThrow(() -> new RuntimeException("Seance not found"));

        if(!e.getVoeux().contains(s)) {
            e.getVoeux().add(s);
        }

        return enseignantRepository.save(e);
    }

 @Override
    public Enseignant removeVoeu(Long idEnseignant, Long idSeance) {

        Enseignant e = getById(idEnseignant);
        Seance s = seanceRepository.findById(idSeance)
                .orElseThrow(() -> new RuntimeException("Seance not found"));

        e.getVoeux().remove(s);
        return enseignantRepository.save(e);
    }


}





