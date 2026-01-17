package org.ahmed.Gestion_des_surveillances.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import java.util.Set;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(exclude = {"enseignants", "seance"})
public class Matiere {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    private String nom;
    private int nbPaquets;

    @ManyToMany(mappedBy = "matieres")
    @JsonIgnore
    private Set<Enseignant> enseignants;

    @ManyToOne
    @JoinColumn(name = "seance_id")
    private Seance seance;
}
