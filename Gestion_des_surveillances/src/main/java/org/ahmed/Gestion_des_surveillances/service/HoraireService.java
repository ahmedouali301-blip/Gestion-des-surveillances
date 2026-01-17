package org.ahmed.Gestion_des_surveillances.service;

import java.util.List;

import org.ahmed.Gestion_des_surveillances.entity.Horaire;

public interface HoraireService {
    Horaire add(Horaire h);
    List<Horaire> getAll();
    Horaire getById(Long id);
    Horaire update(Long id, Horaire h);
    void delete(Long id);
}
