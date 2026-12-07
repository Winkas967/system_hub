package winkas.system_hub.sector;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SectorRepository extends JpaRepository<Sector, Integer>{
    public Optional<Sector> findByName(String name);
}
