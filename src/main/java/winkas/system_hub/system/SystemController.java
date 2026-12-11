package winkas.system_hub.system;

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

import winkas.system_hub.system.dto.SystemRequest;
import winkas.system_hub.system.dto.SystemResponse;

@RestController 
@RequestMapping("/api/system")
public class SystemController {
    
    private final SystemService systemService;

    public SystemController(SystemService systemService) {
        this.systemService = systemService;
    }

    @GetMapping 
    public List<SystemResponse> findAll() {
        return systemService.findAll();
    }

    @GetMapping("/{id}")
    public SystemResponse findById(@PathVariable Integer id) {
        return systemService.findById(id);
    }

    @GetMapping("/name/{name}")
    public SystemResponse findByName(@PathVariable String name) {
        return systemService.findByName(name);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping 
    public SystemResponse create(@RequestBody SystemRequest request) {
        return systemService.create(request);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public SystemResponse update(
        @RequestBody SystemRequest request,
        @PathVariable Integer id) {
            return systemService.update(request, id);
        }

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/deactivate/{id}")
    public SystemResponse deactivate(@PathVariable Integer id) {
        return systemService.deactivate(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/activate/{id}")
    public SystemResponse activated(@PathVariable Integer id){
        return systemService.activate(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {

        systemService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
