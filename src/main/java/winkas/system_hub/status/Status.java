package winkas.system_hub.status;

import java.time.OffsetDateTime;

import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table(name = "status")
@Getter
@Setter 
@NoArgsConstructor
public class Status {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, insertable = false)
    private boolean is_active = true;

    @Column(nullable = false, insertable = false, updatable = false)
    private OffsetDateTime created_at = OffsetDateTime.now();
}
