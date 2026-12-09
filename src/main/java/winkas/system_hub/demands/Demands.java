package winkas.system_hub.demands;

import java.time.OffsetDateTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import winkas.system_hub.priority.Priority;
import winkas.system_hub.status.Status;
import winkas.system_hub.system.Systems;
import winkas.system_hub.users.Users;

@Entity
@Table(name = "demands")
@Getter
@Setter
@NoArgsConstructor
public class Demands {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(
        name = "id_users",
        nullable = false,
        foreignKey = @ForeignKey(name = "fk_users")
    )
    private Users users;

    @ManyToOne
    @JoinColumn(
        name = "id_system",
        nullable = false,
        foreignKey = @ForeignKey(name = "fk_system")
    )
    private Systems system;

    @ManyToOne
    @JoinColumn(
        name = "id_priority",
        nullable = false,
        foreignKey = @ForeignKey(name = "fk_priority")
    )
    private Priority priority;

    @ManyToOne
    @JoinColumn(
        name = "id_status",
        nullable = false,
        foreignKey = @ForeignKey(name = "fk_status")
    )
    private Status status;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false, updatable = false)
    private OffsetDateTime created_at = OffsetDateTime.now();

    @Column(nullable = false)
    private OffsetDateTime deadline;

    @Column
    private OffsetDateTime completed_at;
}   