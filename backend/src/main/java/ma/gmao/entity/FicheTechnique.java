package ma.gmao.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Entity
@Table(name = "fiches_techniques")
@Getter
@Setter
@NoArgsConstructor
public class FicheTechnique {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String fabricant;

    @Column(nullable = false, length = 255)
    private String modele;

    @Column(length = 150)
    private String numeroSerie;

    private LocalDate dateMiseEnService;

    @Column(length = 5000)
    private String specificationsTechniques;

    @Column(length = 2048)
    private String lienDocument;

    @OneToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(
            name = "equipement_id",
            nullable = false,
            unique = true,
            updatable = false,
            foreignKey = @ForeignKey(
                    name = "fk_fiches_techniques_equipement"
            )
    )
    private Equipement equipement;

    @Version
    @Column(nullable = false)
    private Long version;

    @Column(nullable = false, updatable = false)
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
}