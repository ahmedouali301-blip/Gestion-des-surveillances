package org.ahmed.Gestion_des_surveillances.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import java.time.LocalDate;
import java.util.Set;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(exclude = {"matieresPlanifiees", "enseignantsVoeux"})
public class Seance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    private LocalDate dateEpreuve;

    @ManyToOne
    @JoinColumn(name = "horaire_id")
    private Horaire horaire;

    @OneToMany(mappedBy = "seance", cascade = CascadeType.ALL)
    @JsonIgnore
    private Set<Matiere> matieresPlanifiees;

    @ManyToMany(mappedBy = "voeux")
    @JsonIgnore
    private Set<Enseignant> enseignantsVoeux;
}
