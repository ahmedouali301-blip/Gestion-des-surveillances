package org.ahmed.Gestion_des_surveillances.controller;

import org.ahmed.Gestion_des_surveillances.entity.Horaire;
import org.ahmed.Gestion_des_surveillances.service.HoraireService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/horaires")
@CrossOrigin(origins = "*")
public class HoraireController {

    @Autowired
    private HoraireService horaireService;

    @PostMapping
    public Horaire add(@RequestBody Horaire h) {
        return horaireService.add(h);
    }

    @GetMapping
    public List<Horaire> getAll() {
        return horaireService.getAll();
    }

    @GetMapping("/{id}")
    public Horaire getById(@PathVariable Long id) {
        return horaireService.getById(id);
    }

    @PutMapping("/{id}")
    public Horaire update(@PathVariable Long id, @RequestBody Horaire updated) {
        return horaireService.update(id, updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        horaireService.delete(id);
    }
}
