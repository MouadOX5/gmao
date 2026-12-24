package ma.gmao.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import ma.gmao.enums.EtatEquipement;
import org.hibernate.annotations.Immutable;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Objects;

@Entity
@Table(
        name = "historiques_etats",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_historique_equipement_version",
                        columnNames = {
                                "equipement_id",
                                "version_equipement"
                        }
                )
        }
)
@Immutable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class HistoriqueEtat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(
            name = "equipement_id",
            nullable = false,
            updatable = false,
            foreignKey = @ForeignKey(
                    name = "fk_historiques_etats_equipement"
            )
    )
    private Equipement equipement;

    @Enumerated(EnumType.STRING)
    @Column(
            name = "ancien_etat",
            nullable = false,
            updatable = false,
            length = 30
    )
    private EtatEquipement ancienEtat;

    @Enumerated(EnumType.STRING)
    @Column(
            name = "nouvel_etat",
            nullable = false,
            updatable = false,
            length = 30
    )
    private EtatEquipement nouvelEtat;

    @Column(
            name = "date_changement",
            nullable = false,
            updatable = false
    )
    private LocalDateTime dateChangement;

    @Column(
            length = 1000,
            updatable = false
    )
    private String commentaire;

    @Column(
            name = "version_equipement",
            nullable = false,
            updatable = false
    )
    private Long versionEquipement;

    public HistoriqueEtat(
            Equipement equipement,
            EtatEquipement ancienEtat,
            String commentaire
    ) {

        this.equipement = Objects.requireNonNull(
                equipement,
                "L'équipement est obligatoire"
        );

        this.ancienEtat = Objects.requireNonNull(
                ancienEtat,
                "L'ancien état est obligatoire"
        );

        this.nouvelEtat = Objects.requireNonNull(
                equipement.getEtat(),
                "Le nouvel état est obligatoire"
        );

        if (this.ancienEtat == this.nouvelEtat) {

            throw new IllegalArgumentException(
                    "L'ancien état et le nouvel état doivent être différents"
            );
        }

        this.versionEquipement = Objects.requireNonNull(
                equipement.getVersion(),
                "La version de l'équipement est obligatoire"
        );

        this.commentaire = commentaire;

        this.dateChangement = LocalDateTime.now(
                ZoneOffset.UTC
        );
    }
}