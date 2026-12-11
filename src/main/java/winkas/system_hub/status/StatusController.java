package winkas.system_hub.status;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import winkas.system_hub.status.dto.StatusRequest;
import winkas.system_hub.status.dto.StatusResponse;

@RestController 
@RequestMapping("/api/status")
public class StatusController {
    
    private final StatusService statusService;

    public StatusController(StatusService statusService) {
        this.statusService = statusService;
    }

    @GetMapping 
    public List<StatusResponse> findAll() {
        return statusService.findAll();
    }

    @GetMapping("/{name}")
    public StatusResponse findByName(@PathVariable String name) {
        return statusService.findByName(name);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping 
    public StatusResponse create(@RequestBody StatusRequest request) {
        return statusService.create(request);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public StatusResponse update(@RequestBody StatusRequest request, @PathVariable Integer id) {
        return statusService.update(request, id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/deactivate/{id}")
    public StatusResponse deactivate(@PathVariable Integer id) {
        return statusService.deactivate(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/activate/{id}")
    public StatusResponse activate(@PathVariable Integer id) {
        return statusService.activate(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {

        statusService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
