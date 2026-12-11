package winkas.system_hub.sector;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import winkas.system_hub.sector.dto.SectorRequest;
import winkas.system_hub.sector.dto.SectorResponse;


@RestController 
@RequestMapping("/api/sector")
public class SectorController {
    
    private final SectorService sectorService;

    public SectorController(SectorService sectorService) {
        this.sectorService = sectorService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<SectorResponse> findAll() {
        return sectorService.findAll();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public SectorResponse findById(@PathVariable Integer id) {
        return sectorService.findById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/name/{name}")
    public SectorResponse findByName(@PathVariable String name) {
        return sectorService.findByName(name);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping 
    public SectorResponse create(@RequestBody SectorRequest request) {
        return sectorService.create(request);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public SectorResponse update(
        @RequestBody  SectorRequest request,
        @PathVariable Integer id) {
            
            return sectorService.update(request, id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {

        sectorService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
