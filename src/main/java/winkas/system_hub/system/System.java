package winkas.system_hub.system;

import jakarta.persistence.*;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table(name = "system")
@Getter 
@Setter 
@NoArgsConstructor 
public class System {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column (nullable = false)
    String name;

    @Column 
    String description;

    @Column (nullable = false)
    String link;

    @Column (nullable = false)
    boolean is_active;
}
