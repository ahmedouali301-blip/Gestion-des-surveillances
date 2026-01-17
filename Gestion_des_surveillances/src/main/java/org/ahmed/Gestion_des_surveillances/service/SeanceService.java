package org.ahmed.Gestion_des_surveillances.service;

import java.util.List;
import org.ahmed.Gestion_des_surveillances.entity.Seance;

public interface SeanceService {
    Seance add(Seance s);
    List<Seance> getAll();
    Seance getById(Long id);
    Seance update(Long id, Seance s);
    void delete(Long id);
}

