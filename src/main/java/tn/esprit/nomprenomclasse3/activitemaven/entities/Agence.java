package tn.esprit.nomprenomclasse3.activitemaven.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Agence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAgence;

    @Column(nullable = false, length = 100)
    private String nom;

    @Column(length = 50)
    private String ville;

    @Column(length = 200)
    private String adresse;

    @Column(length = 20)
    private String telephone;

    @JsonManagedReference("agence-vehicules")
    @OneToMany(mappedBy = "agence", fetch = FetchType.LAZY)
    @ToString.Exclude
    @Builder.Default
    private List<Vehicule> vehicules = new ArrayList<>();

    @JsonManagedReference("agence-employes")
    @OneToMany(mappedBy = "agence", fetch = FetchType.LAZY)
    @ToString.Exclude
    @Builder.Default
    private List<Employe> employes = new ArrayList<>();

    public void addEmploye(Employe employe) {
        if (!this.employes.contains(employe)) {
            this.employes.add(employe);
        }
        employe.setAgence(this);
    }

    public void removeEmploye(Employe employe) {
        this.employes.remove(employe);
        employe.setAgence(null);
    }

    public void addVehicule(Vehicule vehicule) {
        if (!this.vehicules.contains(vehicule)) {
            this.vehicules.add(vehicule);
        }
        vehicule.setAgence(this);
    }

    public void removeVehicule(Vehicule vehicule) {
        this.vehicules.remove(vehicule);
        vehicule.setAgence(null);
    }
}
