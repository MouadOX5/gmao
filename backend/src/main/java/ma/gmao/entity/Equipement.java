package ma.gmao.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ma.gmao.enums.EtatEquipement;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "equipements")
@Getter
@Setter
@NoArgsConstructor
public class Equipement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
            nullable = false,
            length = 100
    )
    private String reference;

    @Column(
            nullable = false,
            length = 255
    )
    private String nom;

    @Column(length = 1000)
    private String description;

    @Setter(AccessLevel.NONE)
    @Enumerated(EnumType.STRING)
    @Column(
            nullable = false,
            length = 30
    )
    private EtatEquipement etat = EtatEquipement.EN_SERVICE;

    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(
            name = "atelier_id",
            nullable = false,
            foreignKey = @ForeignKey(
                    name = "fk_equipements_atelier"
            )
    )
    private Atelier atelier;

    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(
            name = "type_machine_id",
            nullable = false,
            foreignKey = @ForeignKey(
                    name = "fk_equipements_type_machine"
            )
    )
    private TypeMachine typeMachine;

    @Column(
            nullable = false,
            unique = true,
            updatable = false
    )
    private UUID clientUuid = UUID.randomUUID();

    @Version
    @Column(nullable = false)
    private Long version;

    @Column(
            nullable = false,
            updatable = false
    )
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {

        createdAt = LocalDateTime.now(ZoneOffset.UTC);
        updatedAt = createdAt;
    }

    @PreUpdate
    public void preUpdate() {

        updatedAt = LocalDateTime.now(ZoneOffset.UTC);
    }

    public void changerEtat(EtatEquipement nouvelEtat) {

        this.etat = Objects.requireNonNull(
                nouvelEtat,
                "Le nouvel état est obligatoire"
        );
    }
}