package winkas.system_hub.system;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SystemRepository extends JpaRepository<Systems, Integer> {
    
    public Optional<Systems> findByName(String name);
}
