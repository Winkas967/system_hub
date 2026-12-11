package winkas.system_hub.priority;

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

import winkas.system_hub.priority.dto.PriorityRequest;
import winkas.system_hub.priority.dto.PriorityResponse;

@RestController 
@RequestMapping("/api/priority") 
public class PriorityController {
    
    private final PriorityService priorityService;

    public PriorityController(PriorityService priorityService) {
        this.priorityService = priorityService;
    }


    @GetMapping 
    public List<PriorityResponse> findAll() {
        return priorityService.findAll();
    }

    @GetMapping("/{prioriry}")
    public PriorityResponse findByPriority(@PathVariable String prioriry) {
        return priorityService.findByPriority(prioriry);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping 
    public PriorityResponse create(@RequestBody PriorityRequest request) {
        return priorityService.create(request);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{prioriry}")
    public PriorityResponse update(@RequestBody PriorityRequest request, @PathVariable String prioriry) {
        return priorityService.update(request, prioriry);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {

        priorityService.delete(id);

        return ResponseEntity.noContent().build();
    }

}
