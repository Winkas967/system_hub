package winkas.system_hub.system_users;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import winkas.system_hub.system.Systems;
import winkas.system_hub.users.Users;

@Entity
@Table(name = "system_users")
@Getter
@Setter
@NoArgsConstructor
public class System_users {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "id_users",
        nullable = false,
        foreignKey = @ForeignKey(name = "fk_users")
    )
    private Users users;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "id_system",
        nullable = false,
        foreignKey = @ForeignKey(name = "fk_system")
    )
    private Systems system;
}
