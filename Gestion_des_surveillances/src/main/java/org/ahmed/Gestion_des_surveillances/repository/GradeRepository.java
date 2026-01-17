package org.ahmed.Gestion_des_surveillances.repository;

import org.ahmed.Gestion_des_surveillances.entity.Grade;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GradeRepository extends JpaRepository<Grade, Long> {
	
}
