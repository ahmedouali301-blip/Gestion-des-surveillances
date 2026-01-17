package org.ahmed.Gestion_des_surveillances.service;

import java.util.List;
import org.ahmed.Gestion_des_surveillances.entity.Grade;

public interface GradeService {
    Grade add(Grade g);
    List<Grade> getAll();
    Grade getById(Long id);
    Grade update(Long id, Grade g);
    void delete(Long id);
}

