package org.ahmed.Gestion_des_surveillances.service.impl;

import java.util.List;
import org.ahmed.Gestion_des_surveillances.entity.Grade;
import org.ahmed.Gestion_des_surveillances.repository.GradeRepository;
import org.ahmed.Gestion_des_surveillances.service.GradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GradeServiceImpl implements GradeService {

    @Autowired
    private GradeRepository gradeRepository;

    @Override
    public Grade add(Grade g) {
        return gradeRepository.save(g);
    }

    @Override
    public List<Grade> getAll() {
        return gradeRepository.findAll();
    }

    @Override
    public Grade getById(Long id) {
        return gradeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Grade not found"));
    }

    @Override
    public Grade update(Long id, Grade g) {
        Grade exist = getById(id);
        exist.setChargeEnseignement(g.getChargeEnseignement());
        exist.setGrade(g.getGrade());
        return gradeRepository.save(exist);
    }

    @Override
    public void delete(Long id) {
        gradeRepository.deleteById(id);
    }
}

