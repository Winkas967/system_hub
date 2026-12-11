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
public class Systems {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column (nullable = false)
    private String name;

    @Column 
    private String description;

    @Column (nullable = false)
    private String link;

    @Column (nullable = false, insertable = false)
    private boolean is_active = true;
}
