package tn.esprit.nomprenomclasse3.activitemaven.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Contrat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idContrat;

    private LocalDate dateSignature;

    private BigDecimal montantTotal;

    private boolean valide;

    @JsonManagedReference("contrat-paiements")
    @OneToMany(
            mappedBy = "contrat",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    @ToString.Exclude
    @Builder.Default
    private List<Paiement> paiements = new ArrayList<>();

    @JsonBackReference("contrat-reservation")
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_reservation")
    @ToString.Exclude
    private Reservation reservation;

    public void addPaiement(Paiement paiement) {
        if (!this.paiements.contains(paiement)) {
            this.paiements.add(paiement);
        }
        paiement.setContrat(this);
    }

    public void removePaiement(Paiement paiement) {
        this.paiements.remove(paiement);
        paiement.setContrat(null);
    }
}
