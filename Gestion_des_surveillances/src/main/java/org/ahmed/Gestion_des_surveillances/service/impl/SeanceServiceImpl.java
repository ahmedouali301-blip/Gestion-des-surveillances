package org.ahmed.Gestion_des_surveillances.service.impl;

import java.util.List;
import org.ahmed.Gestion_des_surveillances.entity.Seance;
import org.ahmed.Gestion_des_surveillances.repository.SeanceRepository;
import org.ahmed.Gestion_des_surveillances.service.SeanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SeanceServiceImpl implements SeanceService {

    @Autowired
    private SeanceRepository seanceRepository;

    @Override
    public Seance add(Seance s) {
        return seanceRepository.save(s);
    }

    @Override
    public List<Seance> getAll() {
        return seanceRepository.findAll();
    }

    @Override
    public Seance getById(Long id) {
        return seanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Seance non trouvée"));
    }

    @Override
    public Seance update(Long id, Seance s) {
        Seance exist = getById(id);

        exist.setDateEpreuve(s.getDateEpreuve());
        exist.setHoraire(s.getHoraire());


        return seanceRepository.save(exist);
    }


    @Override
    public void delete(Long id) {
        seanceRepository.deleteById(id);
    }
}

