package winkas.system_hub.sector;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SectorRepository extends JpaRepository<Sector, Integer>{
    public List<Sector> findByName(String name);
}
