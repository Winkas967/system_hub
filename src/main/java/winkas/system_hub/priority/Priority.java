package winkas.system_hub.priority;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table(name = "priority")
@Getter 
@Setter 
@NoArgsConstructor 
public class Priority {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;

    @Column(nullable = false, name = "prioriry")
    String priority;

    @Column(nullable = false)
    int end_date;
}