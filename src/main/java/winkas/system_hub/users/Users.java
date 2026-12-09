package winkas.system_hub.users;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import winkas.system_hub.sector.Sector;

@Entity
@Table(name = "users")
@Getter 
@Setter 
@NoArgsConstructor 
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(
        name = "id_sector",
        nullable = false,
        foreignKey = @ForeignKey(name = "fk_users")
    )
    Sector sector;

    @Column(nullable = false)
    private String name;

    @Column(nullable = true)
    private String email;

    @Column(name = "password_hash", nullable = false)
    private String password_hash;

    @Column(name = "is_active", nullable = false)
    private boolean is_active = true;
}