package winkas.system_hub.demands;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import winkas.system_hub.demands.dto.DemandsRequest;
import winkas.system_hub.demands.dto.DemandsResponse;

@RestController
@RequestMapping("/api/demands")
public class DemandsController {
    
    private final DemandsService demandsService;

    public DemandsController(DemandsService demandsService) {
        this.demandsService = demandsService;
    }

    @GetMapping
    public List<DemandsResponse> findAll(){
        return demandsService.findAll();
    }

    @GetMapping("/{id}")
    public DemandsResponse findById(@PathVariable Integer id) {
        return demandsService.findById(id);
    }

    @PostMapping
    public DemandsResponse create(@RequestBody DemandsRequest request) {
        return demandsService.create(request);
    }

    @PutMapping("/{id}")
    public DemandsResponse update(@RequestBody DemandsRequest request, @PathVariable Integer id) {
        return demandsService.update(request, id);
    }

    @PatchMapping("/{id}")
    public DemandsResponse updateDate(@PathVariable Integer id) {
        return demandsService.updateDate(id);
    }
}
