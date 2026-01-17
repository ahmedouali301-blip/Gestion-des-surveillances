package org.ahmed.Gestion_des_surveillances.test;

import static org.junit.jupiter.api.Assertions.*;
import org.ahmed.Gestion_des_surveillances.entity.Enseignant;
import org.ahmed.Gestion_des_surveillances.entity.Grade;
import org.ahmed.Gestion_des_surveillances.entity.Matiere;
import org.ahmed.Gestion_des_surveillances.service.impl.EnseignantServiceImpl;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Field;

import java.util.HashSet;
import java.util.Set;

class EnseignantServiceTest {

    private final EnseignantServiceImpl enseignantService = new EnseignantServiceImpl();
    
    @Test
    void testCalculerChargeSurveillance_AvecMatieres_Dynamique() throws Exception {

        Grade grade = new Grade();
        grade.setChargeEnseignement(10);

        Enseignant enseignant = new Enseignant();
        enseignant.setGrade(grade);

        Field idField = Matiere.class.getDeclaredField("id");
        idField.setAccessible(true);

        Set<Matiere> matieres = new HashSet<>();
        for (int i = 1; i <= 5; i++) {
        	
            Matiere matiere = new Matiere();
            idField.set(matiere, (long) i);
            matieres.add(matiere);
        }

        enseignant.setMatieres(matieres);

        int result = enseignantService.calculerChargeSurveillance(enseignant);

        assertEquals(10, result); // (10 * 1.5) - 5 = 10
    }


}
