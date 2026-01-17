package org.ahmed.Gestion_des_surveillances.service.impl;

import java.util.List;
import org.ahmed.Gestion_des_surveillances.entity.Horaire;
import org.ahmed.Gestion_des_surveillances.repository.HoraireRepository;
import org.ahmed.Gestion_des_surveillances.service.HoraireService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HoraireServiceImpl implements HoraireService {

    @Autowired
    private HoraireRepository horaireRepository;

    @Override
    public Horaire add(Horaire h) {
        return horaireRepository.save(h);
    }

    @Override
    public List<Horaire> getAll() {
        return horaireRepository.findAll();
    }

    @Override
    public Horaire getById(Long id) {
        return horaireRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Horaire non trouvé"));
    }

    @Override
    public Horaire update(Long id, Horaire h) {
        Horaire exist = getById(id);

        exist.setHDebut(h.getHDebut());
        exist.setHFin(h.getHFin());

        return horaireRepository.save(exist);
    }

    @Override
    public void delete(Long id) {
        horaireRepository.deleteById(id);
    }
}


