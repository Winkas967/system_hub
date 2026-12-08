package winkas.system_hub.status;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StatusRepository extends JpaRepository<Status, Integer> {
    
    public Optional<Status> findByName(String name);
}
