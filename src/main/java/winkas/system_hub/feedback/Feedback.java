package winkas.system_hub.feedback;

import java.time.OffsetDateTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import winkas.system_hub.system.Systems;

@Entity
@Table(name = "feedback")
@Getter
@Setter
@NoArgsConstructor
public class Feedback {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "id_system",
        nullable = false,
        foreignKey = @ForeignKey(name = "fk_system")
    )
    private Systems system;

    @Column
    private String name;

    @Column
    private String email;

    @Column(name = "descripion")
    private String description;

    @Column(nullable = false)
    private int score;

    @Column(nullable = false, updatable = false)
    private OffsetDateTime created_at = OffsetDateTime.now();
}
