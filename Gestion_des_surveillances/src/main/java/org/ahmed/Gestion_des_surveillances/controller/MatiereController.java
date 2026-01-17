package org.ahmed.Gestion_des_surveillances.controller;

import org.ahmed.Gestion_des_surveillances.entity.Matiere;
import org.ahmed.Gestion_des_surveillances.service.MatiereService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matieres")
@CrossOrigin(origins = "*")
public class MatiereController {

    @Autowired
    private MatiereService matiereService;

    @PostMapping
    public Matiere add(@RequestBody Matiere m) {
        return matiereService.add(m);
    }

    @GetMapping
    public List<Matiere> getAll() {
        return matiereService.getAll();
    }

    @GetMapping("/{id}")
    public Matiere getById(@PathVariable Long id) {
        return matiereService.getById(id);
    }

    @PutMapping("/{id}")
    public Matiere update(@PathVariable Long id, @RequestBody Matiere updated) {
        return matiereService.update(id, updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        matiereService.delete(id);
    }
    
    @GetMapping("/{id}/voeux/count")
    public ResponseEntity<Integer> getCountVoeux(@PathVariable Long id) {
        Matiere matiere = matiereService.getById(id);
        int count = matiereService.countVoeuxForMatiere(matiere);
        return ResponseEntity.ok(count);
    }
    
    @GetMapping("/{id}/nbenseignants")
    public ResponseEntity<Integer> getNombreEnseignants(@PathVariable Long id) {
        Matiere matiere = matiereService.getById(id);
        if (matiere == null) {
            return ResponseEntity.notFound().build();
        }

        int nombreEns = matiereService.calculerNombreEnsMat(matiere);
        return ResponseEntity.ok(nombreEns);
    }

    

}
