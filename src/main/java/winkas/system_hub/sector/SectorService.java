package winkas.system_hub.sector;

import java.util.List;

import org.springframework.boot.security.autoconfigure.SecurityProperties.User;
import org.springframework.stereotype.Service;

import winkas.system_hub.sector.dto.SectorRequest;
import winkas.system_hub.sector.dto.SectorResponse;

@Service 
public class SectorService {
    
    private final SectorRepository sectorRepository;

    public SectorService(SectorRepository sectorRepository) {
        this.sectorRepository = sectorRepository;
    }

    public List<SectorResponse> findAll() {
        return sectorRepository.findAll()
        .stream()
        .map(this::toResponse)
        .toList();
    }

    public List<SectorResponse> findById(Integer id) {
        return sectorRepository.findById(id)
        .stream()
        .map(this::toResponse)
        .toList();
    }

    public List<SectorResponse> findByName(String name) {
        return sectorRepository.findByName(name)
        .stream()
        .map(this::toResponse)
        .toList();
    }

    public SectorResponse create(SectorRequest request) {

        Sector sector = new Sector();

        sector.setName(request.name());
        sector.set_active(request.is_active());

        Sector saved = sectorRepository.save(sector);

        return toResponse(saved);
    }

    public SectorResponse update(SectorRequest request, Integer id) {

        Sector sector = sectorRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Setor não encontrado"));

        sector.setName(request.name().trim());
        sector.is_active();

        Sector updateSector = sectorRepository.save(sector);

        return toResponse(updateSector);
    }

    public void delete(Integer id) {
        Sector sector = sectorRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Setor não encontrado"));

        sectorRepository.delete(sector);
    }

    private SectorResponse toResponse(Sector sector) {

        return new SectorResponse(
                    sector.getId(),
                    sector.getName(),
                    sector.is_active()
        );
    }
}
