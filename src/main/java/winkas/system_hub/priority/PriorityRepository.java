package winkas.system_hub.priority;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PriorityRepository extends JpaRepository<Priority, Integer> {
    
    public Optional<Priority> findByPriority(String priority);
}   

