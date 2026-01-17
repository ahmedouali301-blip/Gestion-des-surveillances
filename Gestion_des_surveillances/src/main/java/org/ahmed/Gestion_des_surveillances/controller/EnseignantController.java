package org.ahmed.Gestion_des_surveillances.controller;

import org.ahmed.Gestion_des_surveillances.entity.Enseignant;
import org.ahmed.Gestion_des_surveillances.service.EnseignantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enseignants")
@CrossOrigin(origins = "*")
public class EnseignantController {

    @Autowired
    private EnseignantService enseignantService;

    @PostMapping
    public Enseignant add(@RequestBody Enseignant e) {
        return enseignantService.add(e);
    }

    @GetMapping
    public List<Enseignant> getAll() {
        return enseignantService.getAll();
    }

    @GetMapping("/{id}")
    public Enseignant getById(@PathVariable Long id) {
        return enseignantService.getById(id);
    }

    @PutMapping("/{id}")
    public Enseignant update(@PathVariable Long id, @RequestBody Enseignant updated) {
        return enseignantService.update(id, updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        enseignantService.delete(id);
    }
    @GetMapping("/{id}/charge")
    public int getCharge(@PathVariable Long id) {
        Enseignant e = enseignantService.getById(id);
        return enseignantService.calculerChargeSurveillance(e);
    }
    @PostMapping("/{id}/voeux/{idSeance}")
    public Enseignant addVoeu(
            @PathVariable Long id,
            @PathVariable Long idSeance) {
        return enseignantService.addVoeu(id, idSeance);
    }

    @DeleteMapping("/{id}/voeux/{idSeance}")
    public Enseignant removeVoeu(
            @PathVariable Long id,
            @PathVariable Long idSeance) {
        return enseignantService.removeVoeu(id, idSeance);
    }



}
