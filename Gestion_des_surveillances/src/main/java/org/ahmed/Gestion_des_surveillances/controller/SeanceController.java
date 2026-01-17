package org.ahmed.Gestion_des_surveillances.controller;

import org.ahmed.Gestion_des_surveillances.entity.Seance;
import org.ahmed.Gestion_des_surveillances.service.SeanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seances")
@CrossOrigin(origins = "*")
public class SeanceController {

    @Autowired
    private SeanceService seanceService;

    @PostMapping
    public Seance add(@RequestBody Seance s) {
        return seanceService.add(s);
    }

    @GetMapping
    public List<Seance> getAll() {
        return seanceService.getAll();
    }

    @GetMapping("/{id}")
    public Seance getById(@PathVariable Long id) {
        return seanceService.getById(id);
    }

    @PutMapping("/{id}")
    public Seance update(@PathVariable Long id, @RequestBody Seance updated) {
        return seanceService.update(id, updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        seanceService.delete(id);
    }
}
